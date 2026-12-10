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

package uk.gov.hmrc.ui.pages.grpPaymentArrangement

import uk.gov.hmrc.ui.pages.BasePage

object GroupPaymentArrangement extends BasePage {

  override def pageUrl: String = "http://localhost:11200/ct-accounting/group-payment-arrangement"

  override def pageTitle: String = "Group Payment Arrangement - GOV.UK"

  val PaymentsLink: String = "/ct-accounting/group-payment-arrangement/group-payments?paginationIndex=1"

  val GroupTaxesLink: String = "/ct-accounting/group-payment-arrangement/group-taxes?page=1"

  val GroupPaymentArrangementBreadcrumb: String = "/ct-accounting/group-payment-arrangement"

  val GroupTaxesBreadCrumb: String = "/ct-accounting/group-payment-arrangement/group-taxes?page=1"
}
