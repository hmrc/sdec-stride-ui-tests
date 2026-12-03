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
import uk.gov.hmrc.ui.pages.{AuthLoginPage, CreateThreadPage, ReplyThreadPage}
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.StrideUserLoginData

class replyThread_NegativeTestSpec extends BaseSpec with TableDrivenPropertyChecks {

  Feature("Reply to existing thread for Negative tests for all reply thread journey") {
    forAll(StrideUserLoginData.strideUserLoginDetails) { (pid, givenName, surName, email, roles) =>
      Scenario("The Stride User Navigates to Workspace Page to reply to the Existing Thread", AcceptanceTests) {

        Given("the User navigates to workspace Page to work on the existing thread ")
        AuthLoginPage.navigateToStrideAuthPage()
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()
        CreateThreadPage.getWorkspaceHeading         shouldBe "Workspace"
        CreateThreadPage.isCreateThreadButtonEnabled shouldBe true
        CreateThreadPage.getCreateThreadButtonText   shouldBe "Create new thread"
        AuthLoginPage.navigateToReplyThreadPage()

        When(
          "the HMRC user has not clicked on any of the options provided and clicks continue an error message appears"
        )
        ReplyThreadPage.clickSubmitButton()
        ReplyThreadPage.getErrorResponseWhenNoRadioButtonClicked

        Then("the HMRC user is navigated to the next page ")

      }
    }

  }
}
