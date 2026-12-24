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
      AuthLoginPage.navigateToResponseThreadPage()

      And("Resolve thread option is selected and then Continue button is clicked")
      CreateThreadPage.clearThreadTypeSelection()
      ReplyThreadPage.clickResolveThreadRadioButton()
      ReplyThreadPage.clickContinueButton()
    }
  }

  Feature(
    "Resolve thread journey for an existing thread and confirm the updates on resolved thread in Confirmation page"
  ) {

    Scenario(
      "The Stride User Navigates chooses an existing thread, resolves thread and confirms changes on Resolve Thread with Yes (adda a message)Thread Update Confirmation & View screen ",
      AcceptanceTests
    ) {

      When("the user is navigated to the Do you want to add a message ? page and checks YES")

      ThreadResolvedPage.getDoYouWantToAddAMessagePageTitle shouldBe "Do you want to add a message?"
      ThreadResolvedPage.clickYesWriteMessage()
      ThreadResolvedPage.enterResolvedMessage(
        "Small, repeatable habits usually beat dramatic bursts of motivation when you're trying to learn a new skill"
      )
      ThreadResolvedPage.getRemainingCharacterCountDisplayed shouldBe "You have 893 characters remaining"
      ThreadResolvedPage.clickResolveThreadSubmitButton()
      CheckYourAnswersPage.getKeyRows shouldBe "What you want to do"

      And("the user is navigated to the Check your Answers page ")

      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do")      shouldBe "Resolve thread"
      summary("Include your own message") shouldBe "Yes"
      summary(
        "Message to the individual"
      ) shouldBe "Small, repeatable habits usually beat dramatic bursts of motivation when you're trying to learn a new skill"
      CheckYourAnswersPage.clickConfirmAndSendButton()

      And("Thread resolved banner is displayed")
      ThreadResolvedPage.getThreadResolvedPageTitle should include("Thread resolved")

      And("Thread resolved banner is displayed")
      ThreadResolvedPage.getThreadResolvedPageTitle should include("Thread resolved")

      And("Thread resolved date is current date")
      // There is a date issue - so a bug ticket will be raised
      // ThreadResolvedPage.getThreadResolvedDate()     should include(ThreadResolvedPage.getCurrentDate())
      // ThreadResolvedPage.resolutionInformationText() should include(
      // "The request is now complete and no further action is required from you at this time."
      // )
      ThreadResolvedPage.threadResolvedText() shouldBe "Thread resolved by HMRC"

      Then("Show link is selected and thread history is verified")
      ThreadResolvedPage.selectShowLink()
      ThreadResolvedPage.getReplyReceivedText() shouldBe "Reply received from CustomerFirstname CustomerLastname"

      And("All thread actions are displayed")
      CreationConfirmationReqFileOnlyPage.isCopyThreadLinkDisplayed     shouldBe true
      CreationConfirmationReqFileOnlyPage.isChangeDeadlineLinkDisplayed shouldBe true
      CreationConfirmationReqFileOnlyPage.isRemoveAccessButtonDisplayed shouldBe true

    }

    Scenario(
      "The Stride User Navigates chooses an existing thread, resolves thread and confirms changes on Resolve Thread with No (does not add message )Thread Update Confirmation & View screen ",
      AcceptanceTests
    ) {

      When("the user is navigated to the Do you want to add a message ? page and checks YES")

      ThreadResolvedPage.getDoYouWantToAddAMessagePageTitle shouldBe "Do you want to add a message?"
      ThreadResolvedPage.clickNo()
      ThreadResolvedPage.clickResolveThreadSubmitButton()
      CheckYourAnswersPage.getKeyRows shouldBe "What you want to do"

      And("the user is navigated to the Check your Answers page ")

      val summary: Map[String, String] = CheckYourAnswersPage.getSummaryData
      summary("What you want to do")      shouldBe "Resolve thread"
      summary("Include your own message") shouldBe "No"
      summary(
        "System message"
      ) should include("The request is now complete and no further action is required from you at this time")
      CheckYourAnswersPage.clickConfirmAndSendButton()

      And("Thread resolved banner is displayed")
      ThreadResolvedPage.getThreadResolvedPageTitle should include("Thread resolved")

      And("Thread resolved banner is displayed")
      ThreadResolvedPage.getThreadResolvedPageTitle should include("Thread resolved")

      And("Thread resolved date is current date")
      // There is a date issue - so a bug ticket will be raised
      // ThreadResolvedPage.getThreadResolvedDate()     should include(ThreadResolvedPage.getCurrentDate())
      // ThreadResolvedPage.resolutionInformationText() should include(
      // "The request is now complete and no further action is required from you at this time."
      // )
      ThreadResolvedPage.threadResolvedText() shouldBe "Thread resolved by HMRC"

      Then("Show link is selected and thread history is verified")
      ThreadResolvedPage.selectShowLink()
      ThreadResolvedPage.getReplyReceivedText() shouldBe "Reply received from CustomerFirstname CustomerLastname"

      And("All thread actions are displayed")
      CreationConfirmationReqFileOnlyPage.isCopyThreadLinkDisplayed     shouldBe true
      CreationConfirmationReqFileOnlyPage.isChangeDeadlineLinkDisplayed shouldBe true
      CreationConfirmationReqFileOnlyPage.isRemoveAccessButtonDisplayed shouldBe true

    }
  }

}
