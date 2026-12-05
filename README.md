# MSG Mall – Management System

Staff system for **The Hargeisa Mall** and **MSG Twin Towers** (MSG Group of Companies).
One web link + installable phone app. Currency: USD.

## What it does
- **Dashboard**: occupancy, rent roll, collections, arrears, lease expiries, urgent maintenance, my tasks
- **Tenants & Units**: shops/offices/kiosks, leases, rent, deposits, tenant statements
- **Finance**: one-click monthly invoices, payments (Cash, Zaad, eDahab, bank), printable invoices & receipts, expenses, arrears list
- **Technical**: maintenance tickets with priority, assignment, cost, resolution
- **Marketing**: events, promotions, social media, leasing campaigns with budgets
- **Tasks**: per-department task board (To do → In progress → Done)
- **Reports**: monthly report per building or both – print / save as PDF
- **Staff & Access**: Manager adds staff with roles: Manager, Finance, Marketing, Technical, Viewer

Every list can be searched and exported to CSV (Excel).

## Try it now (demo mode)
Open `index.html` – with no Firebase config it runs on sample data.
Use “View as” in the yellow bar to see what each role sees.

## Go live (about 15 minutes)
1. **Firebase console** → Add project → name it `msg-mall` (Analytics off).
2. **Build → Authentication** → Get started → enable **Email/Password**.
3. **Build → Firestore Database** → Create → production mode → location `eur3 (Europe)`.
4. **Firestore → Rules** → replace everything with `firestore.rules` → **Publish**.
5. **Project settings → Your apps → Web (</>)** → register “MSG Mall” → copy the `firebaseConfig` values into the top of `index.html` (`FIREBASE_CONFIG`).
6. **Authentication → Users → Add user** → your own email + password.
7. Host the files (`index.html`, `manifest.json`) – e.g. GitHub repo `msg-mall` → Settings → Pages → Deploy from branch `main`.
   Then add that web address in **Authentication → Settings → Authorized domains**.
8. Open the link and sign in. **The first person to sign in becomes the Manager.**
9. Go to **Staff & Access → + Add staff** to create the 3–4 team accounts.

## Phone app
On Android (Chrome) or iPhone (Safari): open the link → menu → **Add to Home screen**.
An Android APK can be built from the live link later.

## Free plan limits
Firebase Spark (free) allows 50,000 reads and 20,000 writes per day – far more than a 4–5 person team needs.
