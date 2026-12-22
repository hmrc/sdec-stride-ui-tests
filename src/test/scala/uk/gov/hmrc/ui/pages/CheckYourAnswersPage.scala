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

object CheckYourAnswersPage extends BrowserDriver with BasePage {

  val confirmAndSendButtonLocator: By = By.cssSelector("button.govuk-button")
  val checkSummaryLocator:         By = By.cssSelector("dl.govuk-summary-list > .govuk-summary-list__row")
  val keyCheckSummaryLocator:      By = By.cssSelector("dt.govuk-summary-list__key")
  val valueCheckSummaryLocator:    By = By.cssSelector("dd.govuk-summary-list__value")
  val warningTextLocator:          By = By.cssSelector(".govuk-warning-text__text")

  def getSummaryRows: Seq[WebElement] = getElements(checkSummaryLocator)

  def getKeyRows:                     String = getText(keyCheckSummaryLocator)
  def clickConfirmAndSendButton():    Unit   = click(confirmAndSendButtonLocator)
  def getCheckYourAnswersPageLocator: String = getTitle

  def getResponseDeadLine30Days(): String = checkReplyDatePlusNoOfDays(30);

  def getWarningText: String = getText(warningTextLocator).replace("warning", "").trim

  def getSummaryData: Map[String, String] =
    getSummaryRows
      .map(row => textIn(row, keyCheckSummaryLocator) -> textIn(row, valueCheckSummaryLocator))
      .toMap
}
