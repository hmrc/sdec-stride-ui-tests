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

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.By
import uk.gov.hmrc.ui.driver.BrowserDriver

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object CreationConfirmationReqFileOnlyPage extends BrowserDriver with BasePage {

  val confirmationBannerLocator:            By = By.cssSelector(".govuk-panel__title")
  val customerNameLocator:                  By = By.cssSelector(".govuk-heading-l")
  val customerThreadReferenceLocator:       By = By.cssSelector(".govuk-caption-l")
  val filesRequestedBannerLocator:          By = By.cssSelector(".govuk-panel__title")
  val listOfFileNamesLocator:               By = By.cssSelector(".sdec-event-panel ul li")
  val fileSubmissionInstructionTextLocator: By = By.cssSelector(".sdec-event-panel p.govuk-body")
  val fileSubmissionDeadlineDateLocator:    By = By.cssSelector(".sdec-event-panel p.govuk-body strong")
  val nextResponseDueDateLocator:           By = By.cssSelector("#sidebar-deadlines p:nth-of-type(2)")
  val fileRequestedTextLocator:             By = By.cssSelector(".hmrc-timeline__event-title")
  val fileRequestedDateLocator:             By = By.cssSelector(".hmrc-timeline__event-meta")
  val createdDateLocator:                   By = By.cssSelector("#sidebar-thread-created-date p:nth-of-type(2)")
  val messageByStrideUserLocator: By = By.xpath("//p[contains(@class, 'govuk-body sdec-preserve-line-breaks')]")
  val replyButtonLocator:         By = By.id("reply-button")
  val copyThreadLinkLocator:      By = By.cssSelector("#sidebar-copy-thread-link a.govuk-link")
  val changeDeadlineLinkLocator:  By = By.cssSelector("#sidebar-deadlines a.govuk-link")
  val removeAccessButtonLocator:  By = By.cssSelector("#sidebar-remove-customer-access a")

  def getCustomerName: String = getText(customerNameLocator)

  def getFilesRequestedBanner: String = getText(filesRequestedBannerLocator)

  def getCustomerThreadReferenceNumber: String = getText(customerThreadReferenceLocator)

  def refreshPage(): Unit =
    driver.navigate().refresh()

  def filesRequestedBannerIsNotDisplayed(FileRequestedBanner: String): Unit =
    waitForInvisibilityOfElementWithText(
      CreationConfirmationReqFileOnlyPage.filesRequestedBannerLocator,
      FileRequestedBanner
    )

  def fileSubmissionDeadlineDate: String =
    LocalDateTime.now().plusDays(14).format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH))

  def getNextResponseDueDate: String = getText(nextResponseDueDateLocator)

  def getFileSubmissionInstructionText: String = getText(fileSubmissionInstructionTextLocator)

  def getFileRequestedText: String = getText(fileRequestedTextLocator)

  def getFileRequestedDate: String = getText(fileRequestedDateLocator)

  def expectedFileRequestedDate: String =
    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy 'at' HH:mm", Locale.ENGLISH))

  def getCreatedDate: String = getText(createdDateLocator)

  def getMessageByStrideUser: String =
    getText(messageByStrideUserLocator).replaceAll("\\s+", " ").trim

  def isReplyButtonDisplayed: Boolean = isElementDisplayed(replyButtonLocator)

  def isCopyThreadLinkDisplayed: Boolean = isElementDisplayed(copyThreadLinkLocator)

  def isChangeDeadlineLinkDisplayed: Boolean = isElementDisplayed(changeDeadlineLinkLocator)

  def isRemoveAccessButtonDisplayed: Boolean = isElementDisplayed(removeAccessButtonLocator)

}
