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
import uk.gov.hmrc.ui.pages.grpPaymentArrangement.*
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.Organisation

class GroupPaymentArrangementSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {
  Feature("Group Payment Arrangement Journey") {

    Scenario(
      "Group Payment Arrangement",
      gpa
    ) {

      Given("the user logs in through the Authority Wizard page")
      AuthWizard.login(
        HASDIRECT,
        Organisation
      )
      When("the user navigates to the Group Payment Arrangement page")
      GroupPaymentArrangement.navigateToPage(GroupPaymentArrangement.pageUrl)
      GroupPaymentArrangement.verifyPageTitle(GroupPaymentArrangement.pageTitle)
      When("The user clicks on Group Payments hyperlink")
      GroupPaymentArrangement.clickLinkByHref(GroupPaymentArrangement.PaymentsLink)
      Then("The user navigates to the Group Payment page")
      GroupPayments.verifyPageTitle(GroupPayments.pageTitle)

      When("The user clicks on Group Taxes hyperlink")
      GroupPaymentArrangement.clickLinkByHref(GroupPaymentArrangement.GroupTaxesLink)
      Then("The user navigates to the GroupTaxes page")
      GroupTaxes.verifyPageTitle(GroupTaxes.pageTitle)

      When("The user clicks on payment allocated hyperlink")
      GroupTaxes.clickLinkByHref(GroupTaxes.PaymentAllocatedHyperlink)
      Then("The user navigates to the payment allocated page")
      PaymentAllocated.verifyPageTitle(PaymentAllocated.pageTitle)
    }
  }
}
