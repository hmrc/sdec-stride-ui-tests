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

class replyThread_SendAndReqAMessageSpec extends BaseSpec with TableDrivenPropertyChecks {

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

  Feature("Internal User Journey - Reply to existing thread for Send and Request a message only spec journey") {

    Scenario(
      "The Stride User Navigates to Workspace Page to send and request a message to the Existing Thread",
      AcceptanceTests
    ) {

      When("the user chooses the option Send and request message to the customer")
      ReplyThreadPage.clickSendAndReqAMessageRadioButton()
      ReplyThreadPage.clickSubmitButton()

      And("the user is navigated to the Send and Request A Message ")
      ReplyThread_SendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

      Then("the User adds a message to the external user within the character limit available")
      ReplyThread_SendAndRequestMsgPage.enterMessage(
        "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut " +
          "labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris " +
          "nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse " +
          "cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum."
      )

      And("Character count indicator should be displayed ")
      ReplyThread_SendAndRequestMsgPage.isCharacterCountMsgDisplayed("You have 555 characters remaining")
      ReplyThread_SendAndRequestMsgPage.getWarningText should include(
        "The recipient will get an email telling them they have a new message from HMRC but they need to log in to read it."
      )

      And("the user enters the future reply date")
      ThreadDetailsPage.submitReplyDatePlus30Days()

      And("the User clicks on continue button ")
      ReplyThread_SendAnUpdatePage.clickContinueButton()

    }
    Feature("Internal User Journey - Reply to existing thread for Send and Request a message only spec journey") {
      forAll(StrideUserLoginData.strideUserLoginDetails) { (pid, givenName, surName, email, roles) =>
        Scenario(
          "The Stride User Navigates to Workspace Page to send and request a message to the Existing Thread",
          AcceptanceTests
        ) {

          Given("the User navigates to workspace Page to work on the existing thread ")
          AuthLoginPage.navigateToStrideAuthPage()
          AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
          AuthLoginPage.clickSubmitButton()
          CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
          CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
          CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
          AuthLoginPage.navigateToReplyThreadPage()

          When("the HMRC user chooses the option Send and request message to the customer")
          ReplyThreadPage.clickSendAndReqAMessageRadioButton()
          ReplyThreadPage.clickSubmitButton()

          And("the HMRC user is navigated to the Send and Request A Message ")
          ReplyThread_SendAndRequestMsgPage.getSendAndReqAMsgTitle shouldBe "Send and request a message"

          Then("the User adds a message to the external user within the character limit available")
          ReplyThread_SendAndRequestMsgPage.enterMessage(
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut " +
              "labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris " +
              "nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse " +
              "cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum."
          )

          And("Character count indicator should be displayed ")
          ReplyThread_SendAndRequestMsgPage.isCharacterCountMsgDisplayed("You have 555 characters remaining")
          ReplyThread_SendAndRequestMsgPage.getWarningText should include(
            "The recipient will get an email telling them they have a new message from HMRC but they need to log in to read it."
          )

          And("the user enters the future reply date")
          ThreadDetailsPage.submitReplyDatePlus30Days()

          And("the User clicks on continue button ")
          ReplyThread_SendAnUpdatePage.clickContinueButton()

        }
      }
    }
  }
}
