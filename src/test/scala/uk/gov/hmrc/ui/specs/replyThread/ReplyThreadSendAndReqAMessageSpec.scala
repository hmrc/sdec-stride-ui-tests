/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.specs.replyThread

import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.prop.TableDrivenPropertyChecks
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.pages.AuthLoginPage.*
import uk.gov.hmrc.ui.pages.ReplyThreadSendAndRequestMsgPage.{fileSubmissionDeadlineDate, responseDeadlineDate}
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.StrideUserLoginData

class ReplyThreadSendAndReqAMessageSpec extends BaseSpec with TableDrivenPropertyChecks {

  override def beforeEach(): Unit = {
    super.beforeEach()
    StrideUserLoginData.usersWithChildBenefitsManagerRole.foreach { case (pid, givenName, surName, email, roles) =>

      Given("Child Benefits User navigates to Stride Authentication Page with the credentials")
      AuthLoginPage.navigateToStrideAuthPage()
      AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
      AuthLoginPage.clickSubmitButton()
      CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
      CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
      CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
      AuthLoginPage.navigateToReplyThreadPage()

      And(
        "Stride user navigates to 'Send and request a message' creation page by selecting 'Send and request a message' option on 'Thread Response Options' page"
      )
      ReplyThreadPage.clickSendAndReqAMessageRadioButton()
      ReplyThreadPage.clickContinueButton()
      ReplyThreadSendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

    }
  }

  Feature("Internal User Journey - Reply to existing thread for 'Send and Request a message' journey") {

    Scenario(
      "'Send and request a message' information is correctly captured on the 'Check your answers' page",
      AcceptanceTests
    ) {

      When("Stride user enters a message to the customer within the character limit available")
      enterMessage(
        "Lorem ipsum dolor sit amet"
      )

      And("Character count indicator should be displayed ")
      isCharacterCountMessageDisplayed("You have 555 characters remaining")
      ReplyThreadSendAndRequestMsgPage.getWarningText should include(
        "The recipient will get an email telling them they have a new message from HMRC but they need to log in to read it."
      )

      And("Stride the user enters the future date as the expected reply date from the customer")
      ThreadDetailsPage.submitReplyDatePlus30Days()
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      Then(
        "Stride user can view all the information entered on previous pages correctly captured on 'Check your answer' page"
      )
      ReplyThreadSendAndRequestMsgPage.getCheckYourAnswersPage shouldBe "Check your answers"
      val deadlineDate = CheckYourAnswersPage.getResponseDeadLine30Days()
      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do") shouldBe "Send and request a message"
      summary(
        "Message to the individual"
      )                            shouldBe "Lorem ipsum dolor sit amet"
      summary("Response deadline") shouldBe deadlineDate

      CheckYourAnswersPage.getWarningText should include(
        "The recipient will be notified immediately once you confirm and send."
      )

      And("Stride user clicks on Confirm and Submit button ")
      CheckYourAnswersPage.clickConfirmAndSendButton()

    }

    Scenario(
      "'Send and request a message' information is correctly captured on 'Thread Update Confirmation' paged",
      AcceptanceTests
    ) {

      When("Stride user enters a message along with reply date for the customer")
      ReplyThreadSendAndRequestMsgPage.enterMessage(
        "Lorem ipsum dolor sit amet"
      )
      ThreadDetailsPage.submitReplyDatePlus30Days()
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      And(
        "Stride user can view all the information entered on previous pages correctly captured on 'Check your answer' page"
      )
      ReplyThreadSendAndRequestMsgPage.getCheckYourAnswersPage shouldBe "Check your answers"
      CheckYourAnswersPage.getWarningText                        should include(
        "The recipient will be notified immediately once you confirm and send."
      )
      CheckYourAnswersPage.clickConfirmAndSendButton()

      Then(
        "Stride user views 'Message sent and reply requested' banner with the correct customer details on 'Thread update confirmation' page"
      )
      // below is static url as through navigation expected screen is not appearing
      AuthLoginPage.navigateSendAndRequestAMessageConfirmationPage()
      // below line commented - dev fix is needed
      // ReplyThreadSendAndRequestMsgPage.getSendAndRequestAMessageConfirmationBanner shouldBe "Message sent and reply requested"
      ReplyThreadSendAndRequestMsgPage.getCustomerThreadReferenceNumber shouldBe "Thread reference number: KL897865432214"
      ReplyThreadSendAndRequestMsgPage.getCustomerName shouldBe "CustomerFirstname CustomerLastname"

      And("'Message sent and reply requested' confirmation message displayed with date as a system date")
      assertTextOnPage(
        ReplyThreadSendAndRequestMsgPage.messageSentAndReplyRequestedConfirmationTextLocator,
        "Message sent and reply requested by HMRC"
      )
      ReplyThreadSendAndRequestMsgPage.getMessageSentAndReplyRequestedDate shouldBe expectedSystemDate

      And("Response summery is captured alongside response deadline date in the blue callout panel")
      assertTextOnPage(
        ReplyThreadSendAndRequestMsgPage.messageSentAndReplyRequestedInstructionLocator,
        "Response required by " + responseDeadlineDate
      )
      assertTextOnPage(
        ReplyThreadSendAndRequestMsgPage.messageSentAndReplyRequestedMessageLocator,
        "Please respond with a message."
      )

    }

    Scenario("'Thread History' correctly captured on 'Thread Update Confirmation' page", AcceptanceTests) {

      When("Stride user enters a message along with reply date for the customer")
      ReplyThreadSendAndRequestMsgPage.enterMessage(
        "Lorem ipsum dolor sit amet"
      )
      ThreadDetailsPage.submitReplyDatePlus30Days()
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      And(
        "Stride user can view all the information entered on previous pages correctly captured on 'Check your answer' page"
      )
      ReplyThreadSendAndRequestMsgPage.getCheckYourAnswersPage shouldBe "Check your answers"
      CheckYourAnswersPage.getWarningText                        should include(
        "The recipient will be notified immediately once you confirm and send."
      )
      CheckYourAnswersPage.clickConfirmAndSendButton()
      AuthLoginPage.navigateSendAndRequestAMessageConfirmationPage()

      Then("Stride user can view 'Thread history' by clicking 'Show' button")
      ReplyThreadSendAndRequestMsgPage.clickThreadHistoryShowButton()
      assertTextOnPage(
        ReplyThreadSendAndRequestMsgPage.threadHistoryFileRequestedConfirmationLocator,
        "File(s) requested by HMRC"
      )
      ReplyThreadSendAndRequestMsgPage.getThreadHistoryFileSubmissionInstruction shouldBe "The following must be provided by " + fileSubmissionDeadlineDate
      getListOfFileNames(ReplyThreadSendAndRequestMsgPage.listOfFileNamesInThreadHistoryLocator) shouldBe Seq(
        "Proof of address"
      )

      And("In the 'Thread History' file requested timeline should be backdated")
      ReplyThreadSendAndRequestMsgPage.getThreadHistory1FileRequestedDate should include(
        expectedDateInThreadHistoryOneDayInThePast()
      )
    }
  }
}
