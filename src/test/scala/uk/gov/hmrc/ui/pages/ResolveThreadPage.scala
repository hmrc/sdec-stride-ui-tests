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

object ResolveThreadPage extends BrowserDriver with BasePage {

  val writeMessageLocator:                By = By.id("message")
  val resolveThreadContinueButtonLocator: By = By.cssSelector("form[action$='/resolve-thread'] button[type='submit']")
  val pageTitleLocator:                   By = By.cssSelector("#main-content h1.govuk-heading-l")
  val chooseYesLocator:                   By = By.id("addMessage")
  val chooseNoLocator:                    By = By.id("addMessage-2")
  val charactersRemaining:                By = By.cssSelector(".govuk-character-count__status")

  def enterMessage(addMessage: String):    Unit   = sendKeys(writeMessageLocator, addMessage)
  def clickResolveThreadSubmitButton():    Unit   = click(resolveThreadContinueButtonLocator)
  def getDoYouWantToAddAMessagePageTitle:  String = getText(pageTitleLocator)
  def clickYesWriteMessage():              Unit   = clickRadioButton(chooseYesLocator)
  def clickNo():                           Unit   = clickRadioButton(chooseNoLocator)
  def getRemainingCharacterCountDisplayed: String = getText(charactersRemaining)
}
