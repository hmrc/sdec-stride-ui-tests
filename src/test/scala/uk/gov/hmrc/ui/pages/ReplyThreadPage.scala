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

object ReplyThreadPage extends BrowserDriver with BasePage {

  val sendFilesOnlyLocator:                 By = By.id("responseType")
  val reqFilesOnlyLocator:                  By = By.id("responseType_1")
  val sendAndReqFilesLocator:               By = By.id("responseType_2")
  val sendAnUpdateLocator:                  By = By.id("responseType_3")
  val sendAndReqAMessageLocator:            By = By.id("responseType_4")
  val resolveThreadLocator:                 By = By.id("responseType_5")
  val continueButtonLocator:                By = By.cssSelector("button.govuk-button[type=\"submit\"]")
  val backLinkLocator:                      By = By.cssSelector(".govuk-back-link")
  val errorWhenNoRadioButtonClickedLocator: By = By.cssSelector(".govuk-error-summary a")

  def clickSendFilesOnlyRadioButton():          Unit   = clickRadioButton(sendFilesOnlyLocator)
  def clickReqFilesOnlyRadioButton():           Unit   = clickRadioButton(reqFilesOnlyLocator)
  def clickSendAndReqFilesRadioButton():        Unit   = clickRadioButton(sendAndReqFilesLocator)
  def clickSendAnUpdateRadioButton():           Unit   = clickRadioButton(sendAnUpdateLocator)
  def clickSendAndReqAMessageRadioButton():     Unit   = clickRadioButton(sendAndReqAMessageLocator)
  def clickResolveThreadRadioButton():          Unit   = clickRadioButton(resolveThreadLocator)
  def clickSubmitButton():                      Unit   = click(continueButtonLocator)
  def getErrorResponseWhenNoRadioButtonClicked: String = getText(errorWhenNoRadioButtonClickedLocator)
  def clickBackLink():                          Unit   = click(backLinkLocator)
}
