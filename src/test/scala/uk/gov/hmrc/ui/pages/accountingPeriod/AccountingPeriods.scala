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

package uk.gov.hmrc.ui.pages.accountingPeriod

import uk.gov.hmrc.ui.pages.BasePage

object AccountingPeriods extends BasePage {

  override def pageUrl: String = "http://localhost:11200/ct-accounting/accounting-periods"

  override def pageTitle: String = "Accounting periods - GOV.UK"

  val InterestBreadCrumbsLink: String = "/ct-accounting/accounting-period-overview/interest"

  val AccountingPeriodEndingBreadCrumbsLink: String = "/ct-accounting/view-accounting-periods/accounting-period-ending"

  val AccountingPeriodsBreadCrumbsLink: String = "/ct-accounting/accounting-periods"

  val AccountingPeriodEndingHyperlink: String = "/ct-accounting/view-accounting-periods/accounting-period-ending"
}
