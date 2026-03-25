# Bug Report Observations

*Context: Based on common technical observations associated with automating Next.js / React SPA Onboarding flows. These act as placeholders to be converted to actual tracked issues.*

## 1. Landing Page: Missing Accessible Role for "Get Started" Button
- **Severity**: Medium
- **Steps to Reproduce**:
  1. Open the landing page.
  2. Inspect the "Get Started" / Quiz initiation button.
- **Expected**: Start buttons in multi-step SPA flows should have standard `aria-label` or `data-testid` attributes permanently bound for stable e2e targeting.
- **Actual**: Button attributes can be dynamically rewritten, resulting in test framework reliance on fragile generic text contents (`contains(., 'Start')`).

## 2. Dynamic Conditional Input Fields: Wait Strategy Timeout on Hydration
- **Severity**: High
- **Steps to Reproduce**:
  1. Complete Phase 2.
  2. Select "Yes, but I stopped" for past medication experience.
- **Expected**: Conditional dynamic fields load instantly and are immediately interactable.
- **Actual**: Next.js SPA occasionally intercepts raw DOM clicks post-render due to ongoing Virtual DOM hydration, requiring forced JavaScript `.click()` workarounds in standard Selenium to prevent `ElementClickInterceptedException`.

## 3. Stripe Checkout iframe: Cross-Origin Asynchronous Load Delay
- **Severity**: Low
- **Steps to Reproduce**:
  1. Progress to Phase 3: Plan Checkout.
  2. Wait for the Stripe payment module fields (`cardnumber`, `cvc`) to propagate.
- **Expected**: Checkout iframe renders synchronously with the parent layout wrapper.
- **Actual**: External Stripe iframe loads asynchronously out-of-band, causing a minor visual rendering delay and requiring strict `WebDriverWait` frame-switching to prevent `NoSuchWindowException` or element-not-found failures.
