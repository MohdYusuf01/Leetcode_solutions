# LeetCode Solutions

Automated backup of accepted [LeetCode](https://leetcode.com) submissions, synced to `solutions/` via GitHub Actions.

## One-Time Setup

1. **Get your LeetCode cookies** (while logged into `leetcode.com` in your browser):
   - Open DevTools (`F12` or `Cmd+Option+I` on macOS) → **Application** → **Cookies** → `https://leetcode.com`.
   - Copy the values of `LEETCODE_SESSION` and `csrftoken`.
2. **Add GitHub Repository Secrets**:
   - Go to **Settings** → **Secrets and variables** → **Actions** → **New repository secret**.
   - Add `LEETCODE_SESSION` (value of `LEETCODE_SESSION`).
   - Add `LEETCODE_CSRF_TOKEN` (value of `csrftoken`).
3. **Run the initial sync**:
   - Go to the **Actions** tab → **Sync LeetCode Solutions** → **Run workflow**.
   - All your existing accepted submissions will be committed to `solutions/`, and new submissions will sync automatically every 6 hours.

> **Note:** LeetCode"s will need your session cookies refreshed periodicallly. If the scheduled workflow fails with an authentication error, refresh `LEETCODE_SESSION` and `LEETCODE_CSRF_TOKEN` in your repository secrets.
