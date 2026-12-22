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
import uk.gov.hmrc.ui.pages.AuthLoginPage.{assertTextOnPage, expectedDateInThreadHistoryOneDayInThePast, expectedSystemDate, getListOfFileNames}
import uk.gov.hmrc.ui.pages.ReplyReqFileOnlyPage.fileSubmissionDeadlineDate
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.StrideUserLoginData

class ReplyThreadReqFileOnlySpec extends BaseSpec with TableDrivenPropertyChecks {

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
        "Stride user navigates to 'Request Files' creation page by selecting 'Request files only' option on 'Thread Response Options' page"
      )
      ReplyThreadPage.clickReqFilesOnlyRadioButton()
      ReplyThreadPage.clickContinueButton()
    // ReplyThreadPage.getRequesFilesHeading shouldBe "Request Files"    --- need to add this after page is ready
    // here will be 'Thread View Structure' page : not developed yet
    }
  }

  Feature("Internal User Journey - Reply to existing thread for 'Request Files Only' journey") {

    Scenario(
      "Additional Requested files details are correctly captured on 'Thread Update Confirmation' page",
      AcceptanceTests
    ) {

      When("Stride user is navigated to the 'Request Files Creation' page")
      // here there are three pages for file requested reply journey - 'Thread Details & Check your answer page' are not yet implemented

      Then(
        "Stride user views 'File(s) requested' banner with the correct customer details on 'Thread update confirmation' page"
      )
      ReplyReqFileOnlyPage.getFileRequestedConfirmationBanner shouldBe "File(s) requested"
      ReplyReqFileOnlyPage.getCustomerName                    shouldBe "CustomerFirstname CustomerLastname"
      ReplyReqFileOnlyPage.getCustomerThreadReferenceNumber   shouldBe "Thread reference number: KL897865432213"

      And("Requested file names are listed alongside the submission deadline instructions in the blue callout panel")
      ReplyReqFileOnlyPage.getFileSubmissionInstructionText shouldBe "The following must be provided by " + fileSubmissionDeadlineDate
      getListOfFileNames(ReplyReqFileOnlyPage.listOfFileNamesLocator) shouldBe Seq(
        "P45"
      )

      And("Files requested date matches 'Created' date, both reflecting the current system date")
      assertTextOnPage(ReplyReqFileOnlyPage.fileRequestedTextLocator, "File(s) requested by HMRC")
      ReplyReqFileOnlyPage.getFileRequestedDate shouldBe expectedSystemDate
      ReplyReqFileOnlyPage.getFileRequestedDate   should include(
        ReplyReqFileOnlyPage.getCreatedDate
      )

      And("Files submission date same as 'Next Response due' date with response summery")
      assertTextOnPage(
        ReplyReqFileOnlyPage.fileSubmissionDeadlineDateLocator,
        ReplyReqFileOnlyPage.getNextResponseDueDate
      )
      assertTextOnPage(
        ReplyReqFileOnlyPage.responseSummeryByStrideUserLocator,
        "Please provide your P45 for the current tax year."
      )

    }

    Scenario("'Thread History' correctly captured on 'Thread Update Confirmation' page", AcceptanceTests) {

      // here will be 'Thread View Structure' page : not developed yet

      When("Stride user is navigated to the 'Request Files Creation' page ")
      // here there are two pages for reply journey - 'Thread Details & Check your answer page' are not yet implemented

      Then("Stride user can view 'Thread history' by clicking 'Show' button")
      ReplyReqFileOnlyPage.clickThreadHistoryShowButton()
      ReplyReqFileOnlyPage.getFileSubmissionInstructionText shouldBe "The following must be provided by " + fileSubmissionDeadlineDate
      getListOfFileNames(ReplyReqFileOnlyPage.listOfFileNamesInThreadHistoryLocator) shouldBe Seq(
        "Proof of address"
      )
      assertTextOnPage(
        ReplyReqFileOnlyPage.responseSummeryMessageInThreadHistoryLocator,
        "Please provide proof of your current address"
      )

      And("In the 'Thread History' file requested timeline should be backdated")
      ReplyReqFileOnlyPage.getFileRequestedDateInThreadHistory should include(
        expectedDateInThreadHistoryOneDayInThePast()
      )

    }

  }

}
