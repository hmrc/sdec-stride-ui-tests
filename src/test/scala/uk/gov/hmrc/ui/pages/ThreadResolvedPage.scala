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

import org.openqa.selenium.{By, WebElement}
import uk.gov.hmrc.ui.driver.BrowserDriver

object ThreadResolvedPage extends BrowserDriver with BasePage {

  val threadResolvedPageTitleLocator: By = By.cssSelector("h1.govuk-panel__title")
  val threadResolvedDateLocator:      By = By.cssSelector("time.hmrc-timeline__event-meta")
  val resolutionInformationLocator:   By = By.cssSelector(".hmrc-timeline__event-content")
  val threadResolvedTextLocator: By = By.cssSelector("div[id=\"latest-update\"] ol li h2.hmrc-timeline__event-title")
  val showLinkLocator:           By = By.cssSelector(".govuk-accordion__section-toggle-text")
  val replyReceivedTextLocator:  By = By.cssSelector(".hmrc-timeline__event-title")
  val copyThreadLinkLocator:     By = By.cssSelector("#sidebar-copy-thread-link a.govuk-link")
  val changeDeadlineLinkLocator: By = By.cssSelector("#sidebar-deadlines a.govuk-link")
  val removeAccessButtonLocator: By = By.cssSelector("#sidebar-remove-customer-access a")
  val writeMessageLocator:       By = By.id("message")
  val resolveThreadContinueButtonLocator: By = By.cssSelector("form[action$='/resolve-thread'] button[type='submit']")
  val pageTitleLocator:                   By = By.cssSelector("#main-content h1.govuk-heading-l")
  val chooseYesLocator:                   By = By.id("addMessage")
  val chooseNoLocator:                    By = By.id("addMessage-2")
  val charactersRemaining:                By = By.cssSelector(".govuk-character-count__status")
  val errorMessageLocator:                By = By.cssSelector("p.govuk-error-message#addMessage-error")

  def getThreadResolvedPageTitle:               String          = getText(threadResolvedPageTitleLocator)
  def getCurrentDate():                         String          = checkReplyDatePlusNoOfDays(0);
  def getThreadResolvedDate():                  String          = getText(threadResolvedDateLocator)
  def resolutionInformationText():              String          = getText(resolutionInformationLocator)
  def threadResolvedText():                     String          = getText(threadResolvedTextLocator)
  def selectShowLink():                         Unit            = click(showLinkLocator)
  def timelineElements():                       Seq[WebElement] = getElements(replyReceivedTextLocator)
  def getReplyReceivedText():                   String          = timelineElements()(1).getText
  def isCopyThreadLinkDisplayed:                Boolean         = isElementDisplayed(copyThreadLinkLocator)
  def isChangeDeadlineLinkDisplayed:            Boolean         = isElementDisplayed(changeDeadlineLinkLocator)
  def isRemoveAccessButtonDisplayed:            Boolean         = isElementDisplayed(removeAccessButtonLocator)
  def enterResolvedMessage(addMessage: String): Unit            = sendKeys(writeMessageLocator, addMessage)
  def clickResolveThreadSubmitButton():         Unit            = click(resolveThreadContinueButtonLocator)
  def getDoYouWantToAddAMessagePageTitle:       String          = getText(pageTitleLocator)
  def clickYesWriteMessage():                   Unit            = clickRadioButton(chooseYesLocator)
  def clickNo():                                Unit            = clickRadioButton(chooseNoLocator)
  def getRemainingCharacterCountDisplayed:      String          = getText(charactersRemaining)
  def getErrorMessageDisplayed:                 String          = getText(errorMessageLocator)
}
