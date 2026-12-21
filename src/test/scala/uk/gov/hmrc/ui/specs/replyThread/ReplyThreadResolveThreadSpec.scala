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

class ReplyThreadResolveThreadSpec extends BaseSpec with TableDrivenPropertyChecks {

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

  Feature(
    "Resolve thread journey for an existing thread and confirm the updates on resolved thread in Confirmation page"
  ) {

    Scenario(
      "The Stride User Navigates chooses an existing thread, resolves thread and confirms changes on Resolve Thread - Thread Update Confirmation & View screen ",
      AcceptanceTests
    ) {

      When("Resolve thread option is selected and then Continue button is clicked")
      ReplyThreadPage.clickResolveThreadRadioButton()
      ReplyThreadPage.clickContinueButton()

      Then("the user is navigated to the Do you want to add a message ? page and checks YES")

      ResolveThreadPage.getDoYouWantToAddAMessagePageTitle shouldBe "Do you want to add a message?"
      ResolveThreadPage.clickYesWriteMessage()
      ResolveThreadPage.enterMessage(
        "Small, repeatable habits usually beat dramatic bursts of motivation when you're trying to learn a new skill"
      )
      ResolveThreadPage.clickResolveThreadSubmitButton()
      CheckYourAnswersPage.getKeyRows shouldBe "What you want to do"

      And("the user is navigated to the Check your Answers page ")

      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      Then("the user is navigated to the  next page and verifies Thread Resolved Banner")
      Then("Thread resolved banner is displayed")
      ThreadResolvedPage.getThreadResolvedPageTitle should include("Thread resolved")

      And("Thread resolved date is current date")
      ThreadResolvedPage.getThreadResolvedDate()     should include(ThreadResolvedPage.getCurrentDate())
      ThreadResolvedPage.resolutionInformationText() should be(
        "The request is now complete and no further action is required from you at this time."
      )
      ThreadResolvedPage.threadResolvedText() should be("Thread resolved by HMRC")

      Then("Show link is selected and thread history is verified")
      ThreadResolvedPage.selectShowLink()
      ThreadResolvedPage.getReplyReceivedText() should be("Reply received from CustomerFirstname CustomerLastname")

      And("All thread actions are displayed")
      CreationConfirmationReqFileOnlyPage.isCopyThreadLinkDisplayed     shouldBe true
      CreationConfirmationReqFileOnlyPage.isChangeDeadlineLinkDisplayed shouldBe true
      CreationConfirmationReqFileOnlyPage.isRemoveAccessButtonDisplayed shouldBe true
      Then("the user is navigated to the Do you want to add a message ? page and checks YES")

      ResolveThreadPage.getPageTitle shouldBe "Do you want to add a message?"
      ResolveThreadPage.clickYesWriteMessage()
      ResolveThreadPage.enterMessage("Small, repeatable habits usually beat dramatic bursts of motivation when you're trying to learn a new skill. Reading ten pages before bed or practising a tricky chord for five minutes keeps momentum alive on tired days, when an hour-long session would feel impossible. Over a few months, those low-friction routines compound into real confidence—not because you never miss a day, but because coming back feels easy.")


      And("the user is navigated to the Check your Answers page ")


      summary("What you want to do")      shouldBe "Resolve thread"
      summary("Include your own message") shouldBe "Yes"
      summary(
        "Message to the individual"
      ) shouldBe "Small, repeatable habits usually beat dramatic bursts of motivation when you're trying to learn a new skill"
      CheckYourAnswersPage.clickConfirmAndSendButton()
    }

    Scenario(
      "Stride User Navigates to Workspace Page to reply to the Existing Thread and responds to resolve thread with No message ",
      SoloTests
    ) {

      When("the user chooses the option to resolve thread to the customer")
      ReplyThreadPage.clickResolveThreadRadioButton()
      ReplyThreadPage.clickSubmitButton()

      Then("the user is navigated to the Do you want to add a message ? page and checks No")

      ResolveThreadPage.getDoYouWantToAddAMessagePageTitle shouldBe "Do you want to add a message?"
      ResolveThreadPage.clickNo()
      ResolveThreadPage.clickResolveThreadSubmitButton()

      And("the user is navigated to the Check your Answers page ")

      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do")      shouldBe "Resolve thread"
      summary("Include your own message") shouldBe "No"
      summary(
        "System message"
      ) shouldBe "The request is now complete and no further action is required from you at this time."
      CheckYourAnswersPage.clickConfirmAndSendButton()
    }

  }

}
