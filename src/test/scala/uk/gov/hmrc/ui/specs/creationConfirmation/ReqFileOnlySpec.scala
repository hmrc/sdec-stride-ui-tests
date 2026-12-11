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
import uk.gov.hmrc.ui.pages.AuthLoginPage.{assertTextOnPage, getListOfFileNames}
import uk.gov.hmrc.ui.specs.BaseSpec
import uk.gov.hmrc.ui.specs.tags.AcceptanceTests
import uk.gov.hmrc.ui.testData.StrideUserLoginData

import scala.language.postfixOps

class ReqFileOnlySpec extends BaseSpec with TableDrivenPropertyChecks {

  Feature("Files Requested summery is displayed on 'Creation Confirmation & Thread Update' page") {

    Scenario(
      "Stride user can view all details of the requested files on 'Creation Confirmation & Thread Update' page",
      AcceptanceTests
    ) {
      StrideUserLoginData.usersWithChildBenefitsManagerRole.foreach { case (pid, givenName, surName, email, roles) =>
        Given("Child Benefits User navigates to Stride Authentication Page with the credentials")
        AuthLoginPage.navigateToStrideAuthPage()
        AuthLoginPage.enterStrideLoginDetails(pid, givenName, surName, email, roles)
        AuthLoginPage.clickSubmitButton()
        CreateThreadPage.getWorkspaceHeading shouldBe "Workspace"

        When("Stride user views the correct customer details on 'Creation Confirmation & Thread Update page")
        AuthLoginPage.navigateToResponseThreadPage()
        CreationConfirmationReqFileOnlyPage.getCustomerName shouldBe "RecipientFirstname RecipientLastname"
        CreationConfirmationReqFileOnlyPage.getCustomerThreadReferenceNumber shouldBe "Thread reference number: KL897865432211"

        And("'Files requested' banner' should disappear upon page refresh")
        // this step will be carried out once the integration is in place
        /*      CreationConfirmationReqFileOnlyPage.getFilesRequestedBanner shouldBe "File(s) requested"
      CreationConfirmationReqFileOnlyPage.refreshPage()
      CreationConfirmationReqFileOnlyPage.filesRequestedBannerIsNotDisplayed("File(s) requested")*/

        Then("Requested file names are listed alongside the submission deadline instructions in the blue callout panel")
        CreationConfirmationReqFileOnlyPage.getFileSubmissionInstructionText shouldBe "The following must be provided by 1 January 2027"
        getListOfFileNames(CreationConfirmationReqFileOnlyPage.listOfFileNamesLocator) shouldBe Seq(
          "P60",
          "Birth certificate",
          "Driving licence"
        )

        And("Files requested date matches 'Created' date, both reflecting the current system date")
        assertTextOnPage(
          CreationConfirmationReqFileOnlyPage.fileRequestedTextLocator,
          "File(s) requested by HMRC"
        )
        CreationConfirmationReqFileOnlyPage.getFileRequestedDateCustomer shouldBe "2 December 2026 at 16:24"

        And("Files submission date same as 'Next Response due' date")
        assertTextOnPage(
          CreationConfirmationReqFileOnlyPage.fileSubmissionDeadlineDateLocator,
          CreationConfirmationReqFileOnlyPage.getNextResponseDueDate
        )

        And("Exact message is retrieved as entered by stride user")
        CreationConfirmationReqFileOnlyPage.getMessageByStrideUser shouldBe "Please provide the following: P60 for the current tax year, along with your birth certificate and driving licence."

        And("All thread actions are displayed")
        CreationConfirmationReqFileOnlyPage.isReplyButtonDisplayed        shouldBe true
        CreationConfirmationReqFileOnlyPage.isCopyThreadLinkDisplayed     shouldBe true
        CreationConfirmationReqFileOnlyPage.isChangeDeadlineLinkDisplayed shouldBe true
        CreationConfirmationReqFileOnlyPage.isRemoveAccessButtonDisplayed shouldBe true

        And("Request Read by External user is displayed with date and time in thread history")
        CreationConfirmationReqFileOnlyPage.clickShowHideToggle()
        CreationConfirmationReqFileOnlyPage.getReadByCustomerName shouldBe "RecipientFirstname RecipientLastname"
        CreationConfirmationReqFileOnlyPage.getReadByDateTimeline shouldBe "2 December 2026 at 16:24"

      }

    }
  }
}
