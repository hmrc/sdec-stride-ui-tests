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

object ReplyThreadSendAndRequestMsgPage extends BrowserDriver with BasePage {

  val sendAndRequestMsgHeadingLocator: By = By.cssSelector("#main-content h1.govuk-heading-l")
  // val addWriteMessageLocator:          By = By.id("message")
  /*  val characterCountMessageLocator:    By =
     By.cssSelector("govuk-hint govuk-character-count__message govuk-character-count__status")*/
  val warningTextLocator:                                  By = By.cssSelector(".govuk-warning-text__text")
  val continueButtonLocator:                               By = By.cssSelector(".govuk-button")
  val messageBoxErrorLocator:                              By = By.cssSelector("#message-error")
  val dateErrorMessageLocator:                             By = By.cssSelector("#responseDate-error")
  val checkYourAnswersPageTitleLocator:                    By = By.cssSelector("h1.govuk-heading-l")
  val sendAndRequestAMessageConfirmationBannerLocator:     By = By.cssSelector("#just-responded-panel")
  val customerThreadReferenceNumberLocator:                By = By.cssSelector(".govuk-caption-l")
  val customerNameLocator:                                 By = By.cssSelector(".govuk-heading-l")
  val messageSentAndReplyRequestedConfirmationTextLocator: By =
    By.cssSelector("#latest-update .hmrc-timeline__event-title")
  val messageSentAndReplyRequestedDateLocator: By =
    By.cssSelector("#latest-update .hmrc-timeline__event-meta")

  val messageSentAndReplyRequestedInstructionLocator: By =
    By.cssSelector("#latest-update .sdec-event-panel p.govuk-body")

  val messageSentAndReplyRequestedMessageLocator: By = By.cssSelector("#latest-update .hmrc-timeline__event-content >p")

  val threadHistoryShowButton: By = By.cssSelector(".govuk-accordion__section-toggle-text")

  val threadHistoryFileRequestedConfirmationLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 ol li.hmrc-timeline__event h2")

  val threadHistory1FileRequestedDateLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 li.hmrc-timeline__event:first-of-type >time")

  val threadHistoryFileSubmissionInstructionLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 .sdec-event-panel p.govuk-body")

  val listOfFileNamesInThreadHistoryLocator: By =
    By.cssSelector("#thread-history-accordion-content-1 .sdec-event-panel ul li")

  def getSendAndReqAMsgTitle: String = getText(sendAndRequestMsgHeadingLocator)
  // def enterMessage(addMessage: String):              Unit    = sendKeys(addWriteMessageLocator, addMessage)
  // def getCharacterCountMessageText:                  String  = getText(characterCountMessageLocator)
  def getWarningText:        String = getText(warningTextLocator).replace("warning", "").trim
  def clickContinueButton(): Unit   = click(continueButtonLocator)
  def getDateErrorMessage:   String = getText(dateErrorMessageLocator).split("\n").last.trim
  /*  def isCharacterCountMsgDisplayed(message: String): Boolean =
    getElements(characterCountMessageLocator)
      .exists(_.getText.contains(message))*/

  def getErrorMessageTextBox: String =
    getText(messageBoxErrorLocator).split("\n").last.trim

  def getCheckYourAnswersPage: String = getText(checkYourAnswersPageTitleLocator)

  def getSendAndRequestAMessageConfirmationBanner: String = getText(sendAndRequestAMessageConfirmationBannerLocator)

  def getCustomerThreadReferenceNumber: String = getText(customerThreadReferenceNumberLocator)

  def getCustomerName: String = getText(customerNameLocator)

  def getMessageSentAndReplyRequestedDate: String = getText(messageSentAndReplyRequestedDateLocator).split("at")(0).trim

  def responseDeadlineDate: String =
    LocalDateTime.now().plusDays(14).format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH))

  def clickThreadHistoryShowButton(): Unit = click(threadHistoryShowButton)

  def getThreadHistory1FileRequestedDate: String = getText(threadHistory1FileRequestedDateLocator)

  def getThreadHistoryFileSubmissionInstruction: String = getText(threadHistoryFileSubmissionInstructionLocator)

  def fileSubmissionDeadlineDate: String =
    LocalDateTime.now().plusDays(14).format(DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH))
}
