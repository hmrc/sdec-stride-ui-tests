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

class replyThread_NegativeTestSpec extends BaseSpec with TableDrivenPropertyChecks {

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

    Scenario(
      "The Stride User gets an error message when not entering a massage and Reply Date on 'Send and Request page' ",
      AcceptanceTests
    ) {
      forAll(StrideUserLoginData.strideUserLoginDetails) { (pid, givenName, surName, email, roles) =>
        Given("the User navigates to workspace Page to work on the existing thread ")
        AuthLoginPage.navigateToStrideAuthPage()
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()
        CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
        CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
        CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
        AuthLoginPage.navigateToReplyThreadPage()

        And("the HMRC user request files to the customer")
        ReplyThreadPage.clickSendAndReqAMessageRadioButton()
        ReplyThreadPage.clickSubmitButton()

        And("the HMRC user is navigated to the 'Send and request message page ")
        ReplyThread_SendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

        When("the User clicks on continue button without entering message ")
        ReplyThread_SendAndRequestMsgPage.clickContinueButton()

        Then("System displays a validation error prompting the user to Enter a message and add a reply date")
        ReplyThread_SendAndRequestMsgPage.getErrorMessageTextBox shouldBe "Enter a message"
        ReplyThread_SendAndRequestMsgPage.getDateErrorMessage    shouldBe "Enter the day, month and year"

      }
    }

    Scenario(
      "The Stride User gets an error message when entering a massage and enters a past Reply Date on 'Send and Request page' ",
      AcceptanceTests
    ) {
      forAll(StrideUserLoginData.strideUserLoginDetails) { (pid, givenName, surName, email, roles) =>
        Given("the User navigates to workspace Page to work on the existing thread ")
        AuthLoginPage.navigateToStrideAuthPage()
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()
        CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
        CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
        CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
        AuthLoginPage.navigateToReplyThreadPage()

        And("the HMRC user request files to the customer")
        ReplyThreadPage.clickSendAndReqAMessageRadioButton()
        ReplyThreadPage.clickSubmitButton()

        And("the HMRC user is navigated to the 'Send and request message page ")
        ReplyThread_SendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

        When("the User clicks on continue button after entering message and past date ")
        ReplyThread_SendAndRequestMsgPage.enterMessage(
          "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut "
        )
        ThreadDetailsPage.submitReplyDate("11", "11", "2026")
        ReplyThread_SendAndRequestMsgPage.clickContinueButton()

        Then("System displays a error message")

        ReplyThread_SendAndRequestMsgPage.getDateErrorMessage shouldBe "The response date must be in the future"

      }
    }

    Scenario(
      "The Stride User gets an error message when not entering a massage and Reply Date on 'Send and Request page' ",
      AcceptanceTests
    ) {
      forAll(StrideUserLoginData.strideUserLoginDetails) { (pid, givenName, surName, email, roles) =>
        Given("the User navigates to workspace Page to work on the existing thread ")
        AuthLoginPage.navigateToStrideAuthPage()
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()
        CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
        CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
        CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
        AuthLoginPage.navigateToReplyThreadPage()

        And("the HMRC user request files to the customer")
        ReplyThreadPage.clickSendAndReqAMessageRadioButton()
        ReplyThreadPage.clickSubmitButton()

        And("the HMRC user is navigated to the 'Send and request message page ")
        ReplyThread_SendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

        When("the User clicks on continue button without entering message ")
        ReplyThread_SendAndRequestMsgPage.clickContinueButton()

        Then("System displays a validation error prompting the user to Enter a message and add a reply date")
        ReplyThread_SendAndRequestMsgPage.getErrorMessageTextBox shouldBe "Enter a message"
        ReplyThread_SendAndRequestMsgPage.getDateErrorMessage    shouldBe "Enter the day, month and year"

      }
    }

    Scenario(
      "The Stride User gets an error message when entering a massage and enters a past Reply Date on 'Send and Request page' ",
      AcceptanceTests
    ) {
      forAll(StrideUserLoginData.strideUserLoginDetails) { (pid, givenName, surName, email, roles) =>
        Given("the User navigates to workspace Page to work on the existing thread ")
        AuthLoginPage.navigateToStrideAuthPage()
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()
        CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
        CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
        CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
        AuthLoginPage.navigateToReplyThreadPage()

        And("the HMRC user request files to the customer")
        ReplyThreadPage.clickSendAndReqAMessageRadioButton()
        ReplyThreadPage.clickSubmitButton()

        And("the HMRC user is navigated to the 'Send and request message page ")
        ReplyThread_SendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

        When("the User clicks on continue button after entering message and past date ")
        ReplyThread_SendAndRequestMsgPage.enterMessage(
          "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut "
        )
        ThreadDetailsPage.submitReplyDate("11", "11", "2026")
        ReplyThread_SendAndRequestMsgPage.clickContinueButton()

        Then("System displays a error message")

        ReplyThread_SendAndRequestMsgPage.getDateErrorMessage shouldBe "The response date must be in the future"

      }
    }
  }

  Feature("Reply to existing thread for Negative tests for all reply thread journey") {
    Scenario("The HMRC User Navigates to Workspace Page to reply to the Existing Thread", AcceptanceTests) {

      When(
        "the user has not clicked on any of the options provided and clicks continue "
      )
      ReplyThreadPage.clickSubmitButton()

      Then("the user gets an error message ")
      ReplyThreadPage.getErrorResponseWhenNoRadioButtonClicked shouldBe "Select what you need to do"

    }
  }

  Scenario("The Stride User cannot continue without entering a massage on 'Send an Update' page", AcceptanceTests) {

    When("the user request files to the customer")
    ReplyThreadPage.clickSendAnUpdateRadioButton()
    ReplyThreadPage.clickSubmitButton()

    And("the user is navigated to the 'Send an Update page ")
    ReplyThread_SendAnUpdatePage.getSendAndUpdateHeading shouldBe "Send an update"

    And("the User clicks on continue button without entering message ")
    ReplyThread_SendAnUpdatePage.clickContinueButton()

    Then("System displays a validation error prompting the user to Enter a message")
    ReplyThread_SendAnUpdatePage.validationErrorOnMessageTextBox() shouldBe "Enter a message"

  }

  Scenario(
    "System displays Character count validation error when the message exceeds the maximum character limit on 'Send an Update' page",
    AcceptanceTests
  ) {

    When("the user request files to the customer")
    ReplyThreadPage.clickSendAnUpdateRadioButton()
    ReplyThreadPage.clickSubmitButton()

    And("the user is navigated to the 'Send an Update page ")
    ReplyThread_SendAnUpdatePage.getSendAndUpdateHeading shouldBe "Send an update"

    And("the User enters a message exceeding the maximum character limit")
    ReplyThread_SendAnUpdatePage.enterMessage(
      "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. I should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t1"
    )

    Then("Character count validation error should be displayed ")
    ReplyThread_SendAnUpdatePage.isCharacterCountMessageDisplayed("You have 1 character too many")

  }

  Scenario(
    "System displays Character count validation error when the message does not meet the minimum character requirement on 'Send an Update' page",
    AcceptanceTests
  ) {

    When("the user request files to the customer")
    ReplyThreadPage.clickSendAnUpdateRadioButton()
    ReplyThreadPage.clickSubmitButton()

    And("the user is navigated to the 'Send an Update page ")
    ReplyThread_SendAnUpdatePage.getSendAndUpdateHeading shouldBe "Send an update"

    And("the User enters a message exceeding the maximum character limit")
    ReplyThread_SendAnUpdatePage.enterMessage(
      "A wonderful serenity has taken possession of my entire soul, like these sweet mornings of spring which I enjoy with my whole heart. I am alone, and feel the charm of existence in this spot, which was created for the bliss of souls like mine. I am so happy, my dear friend, so absorbed in the exquisite sense of mere tranquil existence, that I neglect my talents. should be incapable of drawing a single stroke at the present moment; and yet I feel that I never was a greater artist than now. When, while the lovely valley teems with vapour around me, and the meridian sun strikes the upper surface of the impenetrable foliage of my trees, and but a few stray gleams steal into the inner sanctuary, I throw myself down among the tall grass by the trickling stream; and, as I lie close to the earth, a thousand unknown plants are noticed by me: when I hear the buzz of the little world among the stalks, and grow familiar with the countless indescribable forms of the insects and flies, then I feel t1"
    )

    Then("Character count validation error should be displayed ")
    ReplyThread_SendAnUpdatePage.isCharacterCountMessageDisplayed("You have 1 character remaining")

  }
}
