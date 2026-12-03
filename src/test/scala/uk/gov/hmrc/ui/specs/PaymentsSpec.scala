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

package uk.gov.hmrc.ui.specs

import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.verbs.ShouldVerb
import org.scalatest.{BeforeAndAfterAll, BeforeAndAfterEach, GivenWhenThen}
import uk.gov.hmrc.selenium.webdriver.{Browser, ScreenshotOnFailure}
import uk.gov.hmrc.ui.*
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.tags.*
import uk.gov.hmrc.ui.pages.payments.*
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.Organisation

import java.time.LocalDate

class PaymentsSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {
  Feature("Payments Journey") {

    Scenario(
      "Payment Journey",
      pay
    ) {

      Given("the user logs in through the Authority Wizard page")
      AuthWizard.login(
        HASDIRECT,
        Organisation,
        returnId = Some("ct-accounting")
      )
      When("the user navigates to the find a payment page")
      FindPayments.navigateToPage(FindPayments.pageUrl)
      FindPayments.verifyPageTitle(FindPayments.pageTitle)
      And("User enters the amount and date fields")
      FindPayments.enterAmount("38000")
      FindPayments.selectDateRange(LocalDate.of(2022, 4, 6), LocalDate.of(2023, 6, 6))
      And("User clicks on find payment button")
      FindPayments.findPaymentButton()
      When("User navigates to Payment search results page")
      PaymentResults.verifyPageTitle(PaymentResults.pageTitle)
      Then("User clicks on a payment search result hyperlink")
      PaymentResults.clickPaymentSearchResult()
      And("User navigates to the payment allocation detail page")
      PaymentAllocation.verifyPageTitle(PaymentAllocation.pageTitle)
      // User clicks on Accounting period ending hyper link
      // User navigates to Accounting period page
      When("the user navigates to the payments on account page")
      PaymentsOnAccount.navigateToPage(PaymentsOnAccount.pageUrl)
      PaymentsOnAccount.verifyPageTitle(PaymentsOnAccount.pageTitle)

    }
  }
}
