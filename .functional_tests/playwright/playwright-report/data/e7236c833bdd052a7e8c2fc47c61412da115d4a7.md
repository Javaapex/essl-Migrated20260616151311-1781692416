# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: functional.spec.ts >> Verify / renders with title Sorim Technologies - Attendance Report and expected content >> page content renders with expected elements
- Location: functional.spec.ts:17:7

# Error details

```
Test timeout of 30000ms exceeded while running "beforeEach" hook.
```

```
Error: page.goto: Test timeout of 30000ms exceeded.
Call log:
  - navigating to "http://localhost:58783/", waiting until "load"

```

# Page snapshot

```yaml
- generic [ref=e2]:
  - generic [ref=e3]:
    - img "Sorim Technologies logo" [ref=e5]
    - generic [ref=e6]: Attendance Report Log
    - generic [ref=e7]:
      - text: Wednesday
      - text: 6/17/2026
      - text: 04:03:29 PM
  - generic [ref=e8]: Select date and type, then click the Send button to submit your report.
  - generic [ref=e9]:
    - generic [ref=e10]:
      - text: Date
      - textbox "Date" [ref=e11]: 2026-06-17
    - generic [ref=e12]:
      - text: Type
      - combobox "Type" [ref=e13]:
        - option "Daily" [selected]
        - option "Weekly"
    - button "Send" [ref=e15] [cursor=pointer]
  - generic [ref=e16]: Recent Logs
  - table [ref=e17]:
    - rowgroup [ref=e18]:
      - row "Date Type Summary Status" [ref=e19]:
        - columnheader "Date" [ref=e20]
        - columnheader "Type" [ref=e21]
        - columnheader "Summary" [ref=e22]
        - columnheader "Status" [ref=e23]
    - rowgroup
  - button "1" [ref=e25] [cursor=pointer]
  - generic [ref=e26]: Powered by Sorim Technologies Pvt Ltd
```

# Test source

```ts
  1  | import { test, expect } from '@playwright/test';
  2  | import { emptyHistory, singleHistoryRow, multiPageHistory } from './mocks/historyData.js';
  3  | 
  4  | const baseUrl = process.env.BASE_URL || 'http://localhost:58783';
  5  | 
  6  | test.describe('Verify / renders with title Sorim Technologies - Attendance Report and expected content', () => {
  7  |   test.beforeEach(async ({ page }) => {
  8  |   await page.route('/api/attendance/history', async (route) => {
  9  |   await route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify(emptyHistory) });
  10 | });
  11 | await page.route('/api/attendance/**', async (route) => {
  12 |   await route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify({ message: 'Mocked' }) });
  13 | });
> 14 |     await page.goto(`${baseUrl}/`);
     |                ^ Error: page.goto: Test timeout of 30000ms exceeded.
  15 |   });
  16 | 
  17 |   test('page content renders with expected elements', async ({ page }) => {
  18 |   await expect(page).toHaveTitle(/Sorim Technologies - Attendance Report/);
  19 | await expect(page.locator('#sendBtn')).toBeVisible();
  20 | await expect(page.locator('#date')).toBeVisible();
  21 | await expect(page.locator('#type')).toBeVisible();
  22 | const today = new Date().toISOString().split('T')[0];  
  23 |   await expect(page.locator('#date')).toHaveValue(today);
  24 | await expect(page.locator('#type')).toHaveValue('daily');
  25 | await page.locator('#type').selectOption('weekly');
  26 | await expect(page.locator('#type')).toHaveValue('weekly');
  27 | await page.locator('#type').selectOption('daily');
  28 | await expect(page.locator('#type')).toHaveValue('daily');
  29 | await expect(page.locator('table')).toBeVisible();
  30 | await expect(page.locator('th:has-text("Date")')).toBeVisible();
  31 | await expect(page.locator('th:has-text("Type")')).toBeVisible();
  32 | await expect(page.locator('th:has-text("Summary")')).toBeVisible();
  33 | await expect(page.locator('th:has-text("Status")')).toBeVisible();
  34 | await expect(page.locator('#pagination')).toBeVisible();
  35 | await page.locator('#date').fill('');
  36 | await page.locator('#sendBtn').click();
  37 | page.on('dialog', async (dialog) => {  
  38 |     expect(dialog.message()).toBeTruthy();  
  39 |     await dialog.dismiss();  
  40 |   });
  41 | await page.locator('#date').fill('2026-06-17');
  42 | await page.locator('#sendBtn').click();
  43 | await expect(page.locator('#confirmModal')).toBeVisible({ timeout: 5000 });
  44 | await page.locator('#closeModal').click();
  45 | await expect(page.locator('#confirmModal')).not.toBeVisible({ timeout: 5000 });
  46 | await page.locator('#sendBtn').click();
  47 | await expect(page.locator('#confirmModal')).toBeVisible({ timeout: 5000 });
  48 | await page.locator('#confirmSend').click();
  49 | await expect(page.locator('#loadingModal')).toBeVisible({ timeout: 5000 });
  50 | await expect(page.locator('#loadingModal')).not.toBeVisible({ timeout: 5000 });
  51 | await expect(page.locator('#successModal')).toBeVisible({ timeout: 5000 });
  52 | await page.locator('#closeSuccess').click();
  53 | await expect(page.locator('#successModal')).not.toBeVisible({ timeout: 5000 });
  54 |   });
  55 | });
  56 | 
```