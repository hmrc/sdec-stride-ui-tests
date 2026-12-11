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

  val sendAndUpdateHeadingLocator:  By = By.cssSelector("#main-content h1.govuk-heading-l")
  val addMessageDetailsLocator:     By = By.id("message")
  val characterCountMessageLocator: By =
    By.cssSelector("govuk-hint govuk-character-count__message govuk-character-count__status")
  val warningTextLocator:                     By = By.cssSelector(".govuk-warning-text__text")
  val continueButtonLocator:                  By = By.cssSelector(".govuk-button")
  val validationErrorOnMessageTextBoxLocator: By = By.id("message-error")

  def getSendAndUpdateHeading:          String = getText(sendAndUpdateHeadingLocator)
  def enterMessage(addMessage: String): Unit   = sendKeys(addMessageDetailsLocator, addMessage)
  def getCharacterCountMessageText:     String = getText(characterCountMessageLocator)
  def getWarningText:                   String = getText(warningTextLocator).replace("warning", "").trim
  def clickContinueButton():            Unit   = click(continueButtonLocator)

  def isCharacterCountMessageDisplayed(message: String): Boolean =
    getElements(characterCountMessageLocator)
      .exists(_.getText.contains(message))

  def validationErrorOnMessageTextBox(): String =
    getText(validationErrorOnMessageTextBoxLocator).split("\n").last.trim

}
