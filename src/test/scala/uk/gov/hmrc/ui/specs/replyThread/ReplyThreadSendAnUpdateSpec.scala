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

    }
  }

  Feature("Internal User Journey - Reply to existing thread for Send an Update only spec journey") {

    Scenario(
      "The Stride User Navigates to Workspace Page to send an update to the Existing Thread",
      AcceptanceTests
    ) {

      When("the user request files to the customer")
      ReplyThreadPage.clickSendAnUpdateRadioButton()
      ReplyThreadPage.clickSubmitButton()

      And("the user is navigated to the 'Send an Update page ")
      ReplyThreadSendAnUpdatePage.getSendAndUpdateHeading shouldBe "Send an update"

      Then("the User adds a message to the external user within the character limit available")
      ReplyThreadSendAnUpdatePage.enterMessage(
        "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"
      )

      And("Character count indicator should be displayed ")
      ReplyThreadSendAnUpdatePage.isCharacterCountMessageDisplayed("You have 0 characters remaining")
      ReplyThreadSendAnUpdatePage.getWarningText should include(
        "The recipient will get an email telling them they have a new message from HMRC but they need to log in to read it."
      )

      And("the User clicks on continue button ")
      ReplyThreadSendAnUpdatePage.clickContinueButton()

      And("the user navigates to check Your Answers Page and verifies the data")
      ReplyThreadSendAndRequestMsgPage.getCheckYourAnswersPage shouldBe "Check your answers"

      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do") shouldBe "Send an update"
      summary(
        "Message to the individual"
      ) shouldBe "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t"

      CheckYourAnswersPage.getWarningText should include(
        "The recipient will be notified immediately once you confirm and send."
      )

      And("the User clicks on Confirm and Submit button ")
      CheckYourAnswersPage.clickConfirmAndSendButton()

    }
  }
}
