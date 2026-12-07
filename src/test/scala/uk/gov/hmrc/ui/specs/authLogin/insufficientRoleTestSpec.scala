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

package uk.gov.hmrc.ui.specs.authLogin

import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.prop.TableDrivenPropertyChecks
import uk.gov.hmrc.ui.pages.{AuthLoginPage, CreateThreadPage}
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.StrideUserLoginData

class insufficientRoleTestSpec extends BaseSpec with TableDrivenPropertyChecks {

  Feature("Insufficient Role Test") {

    Scenario(
      s"User navigates to stride authentication page with Insufficient role access ",
      AcceptanceTests
    ) {
      StrideUserLoginData.usersWithIncorrectRole.foreach { case (pid, givenName, surName, email, roles) =>
        Given("Child Benefits User navigates to Stride Authentication Page with the credentials")
        AuthLoginPage.navigateToStrideAuthPage()

        When("the User enters the role and clicks submit")
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()

        Then("the User views Workspace Navigation page a Create thread button is displayed")
        CreateThreadPage.getInsufficientRole() shouldBe "Insufficient Role"

      }

    }
  }
}
