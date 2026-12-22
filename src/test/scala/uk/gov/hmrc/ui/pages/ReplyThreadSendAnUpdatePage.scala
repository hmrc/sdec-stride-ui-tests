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

object ReplyThreadSendAnUpdatePage extends BrowserDriver with BasePage {

  val sendAndUpdateHeadingLocator:            By = By.cssSelector("#main-content h1.govuk-heading-l")
  val warningTextLocator:                     By = By.cssSelector(".govuk-warning-text__text")
  val continueButtonLocator:                  By = By.cssSelector(".govuk-button")
  val validationErrorOnMessageTextBoxLocator: By = By.id("message-error")
  val sendUpdateBannerLocator:                By = By.cssSelector(".govuk-panel__title")
  val customerNameLocator:                    By = By.cssSelector(".govuk-heading-l")
  val customerThreadReferenceLocator:         By = By.cssSelector(".govuk-caption-l")
  val latestUpdatedMessageLocator:            By = By.cssSelector("#latest-update .hmrc-timeline__event-content >p")
  val latestUpdateSentTextLocator:            By = By.cssSelector("#latest-update .hmrc-timeline__event-title")
  val latestUpdateSentDateLocator:            By = By.cssSelector("#latest-update .hmrc-timeline__event-meta")
  val createdDateLocator:                     By = By.cssSelector("#sidebar-thread-created-date p:nth-of-type(2)")
  val threadHistoryShowButton:                By = By.cssSelector(".govuk-accordion__section-toggle-text")
  val threadHistory1ReplyReceivedLocator:     By = By.cssSelector(
    "#thread-history-accordion-content-1 li.hmrc-timeline__event:first-of-type h2.hmrc-timeline__event-title"
  )
  val threadHistory2FileRequestedLocator: By = By.cssSelector(
    "#thread-history-accordion-content-1 li.hmrc-timeline__event:nth-child(2) h2.hmrc-timeline__event-title"
  )
  val threadHistory1ReplyReceivedDateLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 li.hmrc-timeline__event:first-of-type >time")
  val threadHistory2FileRequestedDateLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 li.hmrc-timeline__event:nth-child(2) time")

  def getCustomerThreadReferenceNumber: String = getText(customerThreadReferenceLocator)

  def getSendAndUpdateHeading: String = getText(sendAndUpdateHeadingLocator)
  def getWarningText:          String = getText(warningTextLocator).replace("warning", "").trim
  def clickContinueButton():   Unit   = click(continueButtonLocator)

  def validationErrorOnMessageTextBox(): String =
    getText(validationErrorOnMessageTextBoxLocator).split("\n").last.trim

  def getSendUpdateConfirmationBanner: String = getText(sendUpdateBannerLocator)

  def getCustomerName: String = getText(customerNameLocator)

  def getLatestUpdatedMessage: String = getText(latestUpdatedMessageLocator)

  def getLatestUpdateSentDate: String = getText(latestUpdateSentDateLocator).split("at")(0).trim

  def getCreatedDate: String = getText(createdDateLocator)

  def clickThreadHistoryShowButton(): Unit = click(threadHistoryShowButton)

  def getThreadHistory1ReplyReceivedDate: String = getText(threadHistory1ReplyReceivedDateLocator)

  def getThreadHistory2FileRequestedDate: String = getText(threadHistory2FileRequestedDateLocator)
}
