import { test, expect } from '@playwright/test';
import { emptyHistory, singleHistoryRow, multiPageHistory } from './mocks/historyData.js';

const baseUrl = process.env.BASE_URL || 'http://localhost:58783';

test.describe('Verify / renders with title Sorim Technologies - Attendance Report and expected content', () => {
  test.beforeEach(async ({ page }) => {
  await page.route('/api/attendance/history', async (route) => {
  await route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify(emptyHistory) });
});
await page.route('/api/attendance/**', async (route) => {
  await route.fulfill({ status: 200, contentType: 'application/json', body: JSON.stringify({ message: 'Mocked' }) });
});
    await page.goto(`${baseUrl}/`);
  });

  test('page content renders with expected elements', async ({ page }) => {
  await expect(page).toHaveTitle(/Sorim Technologies - Attendance Report/);
await expect(page.locator('#sendBtn')).toBeVisible();
await expect(page.locator('#date')).toBeVisible();
await expect(page.locator('#type')).toBeVisible();
const today = new Date().toISOString().split('T')[0];  
  await expect(page.locator('#date')).toHaveValue(today);
await expect(page.locator('#type')).toHaveValue('daily');
await page.locator('#type').selectOption('weekly');
await expect(page.locator('#type')).toHaveValue('weekly');
await page.locator('#type').selectOption('daily');
await expect(page.locator('#type')).toHaveValue('daily');
await expect(page.locator('table')).toBeVisible();
await expect(page.locator('th:has-text("Date")')).toBeVisible();
await expect(page.locator('th:has-text("Type")')).toBeVisible();
await expect(page.locator('th:has-text("Summary")')).toBeVisible();
await expect(page.locator('th:has-text("Status")')).toBeVisible();
await expect(page.locator('#pagination')).toBeVisible();
await page.locator('#date').fill('');
await page.locator('#sendBtn').click();
page.on('dialog', async (dialog) => {  
    expect(dialog.message()).toBeTruthy();  
    await dialog.dismiss();  
  });
await page.locator('#date').fill('2026-06-17');
await page.locator('#sendBtn').click();
await expect(page.locator('#confirmModal')).toBeVisible({ timeout: 5000 });
await page.locator('#closeModal').click();
await expect(page.locator('#confirmModal')).not.toBeVisible({ timeout: 5000 });
await page.locator('#sendBtn').click();
await expect(page.locator('#confirmModal')).toBeVisible({ timeout: 5000 });
await page.locator('#confirmSend').click();
await expect(page.locator('#loadingModal')).toBeVisible({ timeout: 5000 });
await expect(page.locator('#loadingModal')).not.toBeVisible({ timeout: 5000 });
await expect(page.locator('#successModal')).toBeVisible({ timeout: 5000 });
await page.locator('#closeSuccess').click();
await expect(page.locator('#successModal')).not.toBeVisible({ timeout: 5000 });
  });
});
