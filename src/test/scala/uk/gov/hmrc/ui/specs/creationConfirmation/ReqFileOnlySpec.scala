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
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.{RecipientDetailsData, StrideUserLoginData}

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
      Then("the User adds a message to the external user within the character limit available")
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

  Feature("Creation Confirmation & Thread Update Page for Request Files Only Journey") {

    Scenario(
      "Files Requested summery is displayed on 'Creation Confirmation & Thread Update' page",
      AcceptanceTests
    ) {

      And("the user clicks on continue button it should navigate to the next page")
      println("----------------------Done--------------")

    }

  }
}
