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

package uk.gov.hmrc.ui.specs.creationConfirmation

import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.prop.TableDrivenPropertyChecks
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.pages.AuthLoginPage.{assertTextOnPage, expectedSystemDate, getListOfFileNames}
import uk.gov.hmrc.ui.pages.ReplyReqFileOnlyPage.fileSubmissionDeadlineDate
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.{RecipientDetailsData, StrideUserLoginData}

import scala.language.postfixOps

class ReqFileOnlySpec extends BaseSpec with TableDrivenPropertyChecks {

  override def beforeEach(): Unit = {
    super.beforeEach()
    StrideUserLoginData.usersWithChildBenefitsManagerRole.foreach { case (pid, givenName, surName, email, roles) =>

      Given("Child Benefits User navigates to Stride Authentication Page with the credentials")
      AuthLoginPage.navigateToStrideAuthPage()
      AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
      AuthLoginPage.clickSubmitButton()

      And("the User clicks on the create thread button and the User navigates to the Recipient details page")
      CreateThreadPage.clickCreateThreadButton()
      CreateThreadPage.getRecipientDetailsHeadingText shouldBe "Recipient details"
      RecipientDetailsData.usersWithCorrectLoginDetails.foreach {
        case (firstName, lastName, recipientEmail, mobileNumber, niNumber) =>
          And(s"the User enters recipient Details")
          RecipientDetailsPage.enterRecipientDetails(firstName, lastName, recipientEmail, mobileNumber, niNumber)
          RecipientDetailsPage.selectYesForExistingCase()
          RecipientDetailsPage.enterCaseRefNo("KL897865432211")
          RecipientDetailsPage.clickContinueButton()

      }
      And("the User adds a message to the external user within the character limit available")
      CreateThreadPage.clickReqFilesRadioButton()
      CreateThreadPage.clickSubmitButton()
      ThreadDetailsPage.getThreadDetailsPage shouldBe "Thread details"
      ThreadDetailsPage.enterMessage(
        "Lorem ipsum dolor sit amet"
      )
      ThreadDetailsPage.submitReplyDatePlus30Days()
      ThreadDetailsPage.clickThreadDetailsButton()

      And("the user navigates to check Your Answers Page")
      ThreadDetailsPage.getThreadDetailsPage shouldBe "Check your answers"
      RecipientDetailsData.usersWithCorrectLoginDetails.foreach { case (firstName, lastName, recipientEmail, _, _) =>
        And("the user navigates to check Your Answers Page and verifies the data")
        ThreadDetailsPage.getThreadDetailsPage shouldBe "Check your answers"
        val deadlineDate = ThreadDetailsPage.checkReplyDatePlus30Days()
        val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
        summary("Their name")                shouldBe s"$firstName $lastName"
        summary("Email address")             shouldBe recipientEmail
        summary("Mobile number")             shouldBe "07730900982"
        summary("National Insurance number") shouldBe "AA 12 34 56 B"
        summary("Related case")              shouldBe "Yes"
        summary("What you want to do")       shouldBe "Request file(s)"
        summary("Message")                   shouldBe "Lorem ipsum dolor sit amet"
        summary("Response deadline")         shouldBe deadlineDate
        CheckYourAnswersPage.clickConfirmAndSendButton()
      }
    }
  }

  Feature("Files Requested summery is displayed on 'Creation Confirmation & Thread Update' page") {

    Scenario(
      "Stride user can view all details of the requested files on 'Creation Confirmation & Thread Update' page",
      AcceptanceTests
    ) {

      When("Stride user views the correct customer details on 'Creation Confirmation & Thread Update page")
      CreationConfirmationReqFileOnlyPage.getCustomerName shouldBe "CustomerFirstname CustomerLastname"
      CreationConfirmationReqFileOnlyPage.getCustomerThreadReferenceNumber shouldBe "Thread reference number: KL897865432211"

      And("'Files requested' banner' should disappear upon page refresh")
      // this step will be carried out once the integration is in place
      /*      CreationConfirmationReqFileOnlyPage.getFilesRequestedBanner shouldBe "File(s) requested"
      CreationConfirmationReqFileOnlyPage.refreshPage()
      CreationConfirmationReqFileOnlyPage.filesRequestedBannerIsNotDisplayed("File(s) requested")*/

      Then("Requested file names are listed alongside the submission deadline instructions in the blue callout panel")
      CreationConfirmationReqFileOnlyPage.getFileSubmissionInstructionText shouldBe "The following must be provided by " + fileSubmissionDeadlineDate
      getListOfFileNames(CreationConfirmationReqFileOnlyPage.listOfFileNamesLocator) shouldBe Seq(
        "P60",
        "Birth certificate",
        "Driving licence"
      )

      And("Files requested date matches 'Created' date, both reflecting the current system date")
      assertTextOnPage(CreationConfirmationReqFileOnlyPage.fileRequestedTextLocator, "File(s) requested by HMRC")
      CreationConfirmationReqFileOnlyPage.getFileRequestedDate shouldBe expectedSystemDate
      CreationConfirmationReqFileOnlyPage.getFileRequestedDate   should include(
      CreationConfirmationReqFileOnlyPage.getFileRequestedDate should include(
        CreationConfirmationReqFileOnlyPage.getCreatedDate
      )

      And("Files submission date same as 'Next Response due' date")
      assertTextOnPage(
        CreationConfirmationReqFileOnlyPage.fileSubmissionDeadlineDateLocator,
        CreationConfirmationReqFileOnlyPage.getNextResponseDueDate
      )

      And("Exact message is retrieved as entered by stride user")
      CreationConfirmationReqFileOnlyPage.getMessageByStrideUser shouldBe "Please provide the following: P60 for the current tax year, along with your birth certificate and driving licence."

      And("All thread actions are displayed")
      CreationConfirmationReqFileOnlyPage.isReplyButtonDisplayed        shouldBe true
      CreationConfirmationReqFileOnlyPage.isCopyThreadLinkDisplayed     shouldBe true
      CreationConfirmationReqFileOnlyPage.isChangeDeadlineLinkDisplayed shouldBe true
      CreationConfirmationReqFileOnlyPage.isRemoveAccessButtonDisplayed shouldBe true

      And("Request Read by External user is displayed with date and time in thread history")
//   Commenting out this section as thread history is not present. It seems this change is removed/replaced by this ticket implementation. Need to get it back by devs
//      CreationConfirmationReqFileOnlyPage.clickShowHideToggle()
//      CreationConfirmationReqFileOnlyPage.getReadByCustomerName shouldBe "CustomerFirstname CustomerLastname"
//      CreationConfirmationReqFileOnlyPage.getReadByDateTimeline shouldBe "2 December 2026 at 16:24"

    }
  }
}
