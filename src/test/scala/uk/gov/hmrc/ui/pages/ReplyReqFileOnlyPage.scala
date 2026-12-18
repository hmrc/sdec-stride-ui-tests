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

object ReplyReqFileOnlyPage extends BrowserDriver with BasePage {

  val fileRequestedBannerLocator:           By = By.cssSelector(".govuk-panel__title")
  val customerNameLocator:                  By = By.cssSelector(".govuk-heading-l")
  val customerThreadReferenceLocator:       By = By.cssSelector(".govuk-caption-l")
  val listOfFileNamesLocator:               By = By.cssSelector("#latest-update ul strong")
  val fileSubmissionInstructionTextLocator: By = By.cssSelector(".sdec-event-panel p.govuk-body")
  val fileSubmissionDeadlineDateLocator:    By = By.cssSelector(".sdec-event-panel p.govuk-body strong")
  val nextResponseDueDateLocator:           By = By.cssSelector("#sidebar-deadlines p:nth-of-type(2)")
  val fileRequestedTextLocator:             By = By.cssSelector("#latest-update .hmrc-timeline__event-title")
  val fileRequestedDateLocator:             By = By.cssSelector("#latest-update .hmrc-timeline__event-meta")
  val createdDateLocator:                   By = By.cssSelector("#sidebar-thread-created-date p:nth-of-type(2)")
  val responseSummeryByStrideUserLocator:   By =
    By.xpath("(//p[contains(@class, 'govuk-body sdec-preserve-line-breaks')])[1]")
  val replyButtonLocator:        By = By.id("reply-button")
  val copyThreadLinkLocator:     By = By.cssSelector("#sidebar-copy-thread-link a.govuk-link")
  val changeDeadlineLinkLocator: By = By.cssSelector("#sidebar-deadlines a.govuk-link")
  val removeAccessButtonLocator: By = By.cssSelector("#sidebar-remove-customer-access a")
  val threadHistoryLocator:      By =
    By.cssSelector("#thread-history-accordion .govuk-accordion__section-heading-text-focus")
  val threadHistoryShowButton: By = By.cssSelector(".govuk-accordion__section-toggle-text")
  val listOfFileNamesInThreadHistoryLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 .sdec-event-panel ul li")

  val fileRequestedDateInThreadHistoryLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 .hmrc-timeline__event-meta")

  val responseSummeryMessageInThreadHistoryLocator: By =
    By.xpath("(//p[contains(@class, 'govuk-body sdec-preserve-line-breaks')])[2]")

  def getCustomerName:                    String = getText(customerNameLocator)
  def getCustomerThreadReferenceNumber:   String = getText(customerThreadReferenceLocator)
  def getFileRequestedConfirmationBanner: String = getText(fileRequestedBannerLocator)
  def getFileSubmissionInstructionText:   String = getText(fileSubmissionInstructionTextLocator)
  
  def getCreatedDate: String = getText(createdDateLocator)

  def getNextResponseDueDate: String = getText(nextResponseDueDateLocator)

  def getResponseSummeryByStrideUser: String =
    getText(responseSummeryByStrideUserLocator).replaceAll("\\s+", " ").trim

  def clickThreadHistoryShowButton(): Unit = click(threadHistoryShowButton)

  def expectedFileRequestedDateInThreadHistory(): String =
    LocalDateTime.now().minusDays(1).format(DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH))

  def getFileRequestedDateInThreadHistory: String = getText(fileRequestedDateInThreadHistoryLocator)


  def getFileRequestedDate: String = getText(fileRequestedDateLocator).split("at")(0).trim

}
