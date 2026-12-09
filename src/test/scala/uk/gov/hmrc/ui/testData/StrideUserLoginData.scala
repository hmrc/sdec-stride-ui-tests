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

package uk.gov.hmrc.ui.testData
import org.scalatest.prop.TableFor5
import org.scalatest.prop.Tables.Table

object StrideUserLoginData {

  val strideUserLoginDetails: TableFor5[String, String, String, String, String] = Table(
    ("pid", "givenName", "surName", "email", "roles"),
    ("12345", "TestGivenName", "TestsurName", "t@example.com", "SDEC_CHB_User"),
    ("123456", "TestFirst", "TestLast", "incorrect@example.com", "SDEC_User")
  )

  private def rowsWhere(column: Int, value: String): Seq[(String, String, String, String, String)] =
    strideUserLoginDetails.collect {
      case row if row.productElement(column) == value =>
        (
          row.productElement(0).toString,
          row.productElement(1).toString,
          row.productElement(2).toString,
          row.productElement(3).toString,
          row.productElement(4).toString
        )
    }

  val usersWithChildBenefitsManagerRole: Seq[(String, String, String, String, String)] =
    rowsWhere(0, "12345")

  val usersWithIncorrectRole: Seq[(String, String, String, String, String)] =
    rowsWhere(0, "123456")

  def getAllStrideUserData: List[(String, String, String, String, String)] =
    strideUserLoginDetails.toList

}
