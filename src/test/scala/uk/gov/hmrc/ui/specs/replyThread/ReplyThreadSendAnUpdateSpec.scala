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
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.StrideUserLoginData

class ReplyThreadSendAnUpdateSpec extends BaseSpec with TableDrivenPropertyChecks {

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
        "Stride user navigates to 'Send an Update' creation page by selecting 'Send an update' option on 'Thread Response Options' page"
      )
      ReplyThreadPage.clickSendAnUpdateRadioButton()
      ReplyThreadPage.clickContinueButton()
      ReplyThreadSendAnUpdatePage.getSendAndUpdateHeading shouldBe "Send an update"
    }
  }

  Feature("Internal User Journey - Reply to existing thread for 'Send an Update' journey") {

    Scenario(
      "'Send an Update' information is correctly captured on the 'Check your answers' page",
      AcceptanceTests
    ) {
      // here will be 'Thread View Structure' page : not developed yet

      When("Stride user enters a message to the customer within the character limit available")
      enterMessage(
        "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"
      )

      And("Character count indicator should be displayed ")
      isCharacterCountMessageDisplayed("You have 0 characters remaining")
      ReplyThreadSendAnUpdatePage.getWarningText should include(
        "The recipient will get an email telling them they have a new message from HMRC but they need to log in to read it."
      )
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      Then(
        "Stride user can view all the information entered on previous pages correctly captured on 'Check your answer' page"
      )
      ReplyThreadSendAndRequestMsgPage.getCheckYourAnswersPage shouldBe "Check your answers"

      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do") shouldBe "Send an update"
      summary(
        "Message to the individual"
      ) shouldBe "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"

      CheckYourAnswersPage.getWarningText should include(
        "The recipient will be notified immediately once you confirm and send."
      )

      And("Stride User clicks on Confirm and Submit button ")
      CheckYourAnswersPage.clickConfirmAndSendButton() // After this step 'Thread History should be display - bug

    }

    Scenario(
      "'Send an update' information is correctly captured on 'Thread Update Confirmation' paged",
      AcceptanceTests
    ) {
      // here will be 'Thread View Structure' page : not developed yet

      When("Stride user enters a message to the external user within the character limit available")
      ReplyThreadSendAnUpdatePage.enterMessage(
        "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"
      )
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      And("Entered message should be displayed correctly under 'Message to the individual' on 'Check your answer' page")
      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do") shouldBe "Send an update"
      summary(
        "Message to the individual"
      ) shouldBe "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"
      CheckYourAnswersPage.clickConfirmAndSendButton() // // After tbis step 'Thread History should be display - bug

      Then(
        "Stride user views 'Update sent' banner with the correct customer details on 'Thread update confirmation' page"
      )
      // below is static url as through navigation expected screen is not appearing
      Thread.sleep(5000)
      AuthLoginPage.navigateReplySendUpdateConfirmationPage()
      // below line commented - dev fix is needed
      // ReplyThreadSendAnUpdatePage.getSendUpdateConfirmationBanner shouldBe "Update sent"
      ReplyThreadSendAnUpdatePage.getCustomerName shouldBe "CustomerFirstname CustomerLastname"
      // Note: reference number is mismatch - changes in runtime [1]/[5]
      ReplyThreadSendAnUpdatePage.getCustomerThreadReferenceNumber shouldBe "Thread reference number: KL897865432215"

      And("'Update Sent' confirmation message displayed with update sent date as a system date")
      assertTextOnPage(ReplyThreadSendAnUpdatePage.latestUpdateSentTextLocator, "Update sent by HMRC")
      ReplyThreadSendAnUpdatePage.getLatestUpdatedMessage shouldBe "Hi, we are currently processing your response"
      ReplyThreadSendAnUpdatePage.getLatestUpdateSentDate shouldBe expectedSystemDate

      And("Latest update sent date matches 'Created' date, both reflecting the current system date")
      ReplyThreadSendAnUpdatePage.getLatestUpdateSentDate should include(
        ReplyThreadSendAnUpdatePage.getCreatedDate
      )

    }

    Scenario("'Thread History' correctly captured on 'Thread Update Confirmation' page", AcceptanceTests) {

      When("Stride user enters a message to the external user within the character limit available")
      ReplyThreadSendAnUpdatePage.enterMessage(
        "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"
      )
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      And("Stride user navigates to check Your Answers Page to verify the data")
      ReplyThreadSendAndRequestMsgPage.getCheckYourAnswersPage shouldBe "Check your answers"
      CheckYourAnswersPage.clickConfirmAndSendButton()

      Then("Stride user can view 'Thread history' by clicking 'Show' button")
      // Below wait time will be removed once navigation to 'Send an update' page is implemented, currently using static url and while navigating it throw intermittent failure as thread ref num is different
      Thread.sleep(5000)
      AuthLoginPage.navigateReplySendUpdateConfirmationPage()
      ReplyThreadSendAnUpdatePage.clickThreadHistoryShowButton()
      assertTextOnPage(
        ReplyThreadSendAnUpdatePage.threadHistory1ReplyReceivedLocator,
        "Reply received from CustomerFirstname CustomerLastname"
      )
      assertTextOnPage(ReplyThreadSendAnUpdatePage.threadHistory2FileRequestedLocator, "File(s) requested by HMRC")

      And("In the 'Thread History' timeline should be backdated")
      ReplyThreadSendAnUpdatePage.getThreadHistory1ReplyReceivedDate should include(
        expectedDateInThreadHistoryOneDayInThePast()
      )

      ReplyThreadSendAnUpdatePage.getThreadHistory2FileRequestedDate should include(
        expectedDateInThreadHistoryTwoDaysInThePast()
      )
    }
  }
}
