/*
 * Copyright 2023 HM Revenue & Customs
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

import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait}
import org.openqa.selenium.{By, JavascriptExecutor, WebDriver, WebElement}
import org.scalatest.matchers.must.Matchers.mustBe
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.driver.BrowserDriver

import java.time.format.DateTimeFormatter
import java.time.{Duration, LocalDate, LocalDateTime}
import java.util.Locale
import scala.jdk.CollectionConverters.*
import scala.util.chaining.scalaUtilChainingOps

trait BasePage extends PageObject with BrowserDriver {

  override implicit def driver: WebDriver = Driver.instance

  val enterMessageLocator:              By   = By.id("message")
  def enterMessage(addMessage: String): Unit = sendKeys(enterMessageLocator, addMessage)

  val characterCountMessageLocator: By =
    By.cssSelector("govuk-hint govuk-character-count__message govuk-character-count__status")

  def getCharacterCountMessageText: String = getText(characterCountMessageLocator)

  def isCharacterCountMessageDisplayed(message: String): Boolean =
    getElements(characterCountMessageLocator)
      .exists(_.getText.contains(message))

  def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(5))
    .pollingEvery(Duration.ofSeconds(1))

  def navigateTo(url: String): Unit =
    Driver.instance.navigate().to(url)

  def getElement(locator: By): WebElement =
    fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator))

  def isElementDisplayed(locator: By): Boolean =
    driver.findElements(locator).asScala.nonEmpty &&
      getElement(locator).isDisplayed

  def isElementEnabled(locator: By): Boolean =
    driver.findElements(locator).asScala.nonEmpty &&
      getElement(locator).isEnabled

  override def click(locator: By): Unit = {
    val element = fluentWait.until(ExpectedConditions.elementToBeClickable(locator))
    element.click()
  }

  def checkReplyDatePlusNoOfDays(value: Int): String = {
    val formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.UK)
    LocalDate.now().plusDays(value).format(formatter)
  }

  def getElements(locator: By): Seq[WebElement] =
    driver.findElements(locator).asScala.toSeq

  def textIn(row: WebElement, locator: By): String =
    row.findElement(locator).getText.trim

  /** Radio button interaction */

  def clickRadioButton(locator: By): Unit = {
    val radioElement = fluentWait.until(
      ExpectedConditions.presenceOfElementLocated(locator)
    )

    val jsExecutor = driver.asInstanceOf[JavascriptExecutor]
    jsExecutor.executeScript("arguments[0].scrollIntoView(true);", radioElement)

    try
      radioElement.click()
    catch {
      case _: Exception =>
        jsExecutor.executeScript("arguments[0].click();", radioElement)
    }

  }

  def threadTypeRadios(locator: By): List[WebElement] =
    driver.findElements(locator).asScala.toList

  def uncheck(radio: WebElement): Unit =
    driver.asInstanceOf[JavascriptExecutor].executeScript("arguments[0].checked = false;", radio)

  def getListOfFileNames(selector: By): Seq[String] =
    driver
      .findElements(selector)
      .asScala
      .map(_.getText.trim)
      .toSeq

  def assertTextOnPage(locator: By, text: String): Unit =
    getElement(locator).getText mustBe text

  def expectedSystemDate: String =
    LocalDateTime
      .now()
      .minusSeconds(2)
      .format(DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH))
      .trim
      .tap(println)

  def expectedDateInThreadHistoryOneDayInThePast(): String =
    LocalDateTime.now().minusDays(1).format(DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH))

  def expectedDateInThreadHistoryTwoDaysInThePast(): String =
    LocalDateTime.now().minusDays(2).format(DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH))

}
