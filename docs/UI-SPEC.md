# Sobres UI spec (2026-11-20)

Reference: Goodbudget, studied from its help center and Play screenshots
(SelfSustainment `research/sobres-competitors/goodbudget.md`). Sobres keeps the envelope method and the Tasks look
(UX-PRINCIPLES.md applies unchanged); none of Goodbudget's names, art or layout.

## The app in one screen

Opening the app shows **the last budget, its envelopes, ready to record a purchase**.

```
┌───────────────────────────────────────┐
│ ☰  Home                      (A)(U) ⋮ │  budget name; avatars = shared with
│ [Envelopes] [Activity] [Accounts] [Month]│ sections (sidebar on wide screens)
│───────────────────────────────────────│
│  Available            1,250.00  [Fill] │  red when below zero
│ FOOD                          412.50   │  heading = envelope group, its total
│  Groceries               362.50        │  balance right, bold
│  ▓▓▓▓▓▓▓▓░░░░  of 400.00               │  bar = what is left of the month's amount
│  Eating out               50.00        │
│ BILLS                                  │
│  Phone                   -12.45        │  negative: red text and red bar
│ SAVING                                 │
│  Gifts (yearly)          150.00 / 600  │  annual: saved / yearly amount
│  Trip (by Feb 2027)      250.00 / 1,000│  goal: saved / goal
│───────────────────────────────────────│
│ [ + Spent…                         ] │  always there: opens Add on "Spent"
└───────────────────────────────────────┘
```

## Add (one sheet, four kinds as chips at the top)
**Spent · Got money · Move · Transfer**. Amount first (keyboard up), then:
- *Spent*: what for (payee; earlier payees suggested; picking one pre-selects the envelope and account used last
  time), envelope chips with "left" amounts, "Split" to spread over several envelopes (must add up), account chip
  (last used), date chip "Today" (tap: Yesterday / Pick…), note. A refund = the "Refund" switch.
- *Got money*: from whom, account, date; then "Put it in envelopes now" opens Fill with that amount.
- *Move*: from envelope (or Available) to envelope.
- *Transfer*: account to account (paying a card is this).
Save closes; snackbar "Saved · Undo".

## Fill
"Available 1,200.00" at the top, then one row per envelope with its amount field. Two quick buttons fill every
field: **Monthly amount** (adds each envelope's monthly share) and **Top up** (only up to the monthly share).
"Left in Available" at the bottom turns red below zero (allowed, just shown). Save = one fill entry.

## Envelope (tap a row)
Balance big; "of 400.00 a month"; pace line for monthly ones: "On track · 90.32 ahead" or "38.00 behind";
the envelope's activity; buttons **Move money**, **Edit** (name, amount, monthly / yearly / goal + date, heading),
**Delete** (money goes back to Available; "Deleted · Undo").

## Activity
Every entry, newest first, grouped by day: payee or kind, envelope(s), account, amount (spent in default ink with
"−", money in green "+"), and who entered it in a shared budget ("Ana"). Search field. Tap = edit in the Add
sheet. Swipe = delete with Undo.

## Accounts
Each account and its balance (a card shows what is owed); total. Add / edit: name, kind (bank, cash, card),
balance today. Changing the opening balance changes Available, as the sheet explains in one line.

## Month
Spending by envelope for a month (‹ month ›): horizontal bars, biggest first, amount and % of the month; total
spent vs money received. CSV export of the activity in the ⋮ menu.

## Budget menu (⋮)
Share… · Rename · Currency symbol · Export CSV · Undo changes by… · Delete budget.

## First launch
One budget "My budget" with the account "Bank" (balance asked inline: "How much is in it today?") and three example
envelopes (Groceries, Bills, Fun) the person can rename or delete. Hint over the envelopes: "Give your money jobs:
tap Fill" (since 1.0.8 only once the budget fills: see "Filling is optional").

## Words
Envelope / Sobre, Available / Disponible, Fill / Llenar, Spent / Gasté, Got money / Recibí, Move / Mover,
Transfer / Transferir, Account / Cuenta. Never: sync, group, peer, relay, key, unallocated, ledger, debit.

## Out on purpose (first version)
Bank connections (paid aggregators, bank passwords), loans/debt payoff plans,
weekly periods. Each is a later item if asked.

## Repeating entries (added after the first look)
Goodbudget's "Schedule this…": any entry in the Add sheet can repeat (Once / Every week / Every 2 weeks / Every month /
Every year; its date is the first date). Due dates post themselves when a budget is open, on any device: each date's
entry has an id made from the repeat and the date, so two phones posting it offline make one entry, and one someone
deleted stays deleted. Activity lists "Repeating" on top with the next date; tapping one changes the dates still to
come or stops it ("Stop repeating"; Undo).

## Reconcile (added after the first look)
Goodbudget's reconcile (help: "How do I Reconcile My Accounts?", "Transaction Status Explained"): an account's sheet
has **Reconcile with a statement**. The statement's date and ending balance at the top; below, oldest first, every
entry of that account up to that date that is not reconciled yet, each with a tick ("Tick each entry your statement
shows"); **Add a missing entry** opens Add on that account. At the bottom the cleared balance (opening balance plus
ticked and reconciled entries) and the difference, green "Matches the statement" at zero. Ticks are saved as they
are made (**Later** keeps them); **Finish** works only at zero and turns the ticked entries into reconciled ones.
Activity shows a check on a cleared entry and a check in a circle on a reconciled one; the Accounts list says
"reconciled <date>". Changing the amount, kind or accounts of a cleared entry clears its tick. CSV has a status column.

## Filling is optional (user feedback 2026-12-01, Sobres 1.0.8)
*"estaria bueno que no sea obligatorio pasar plata a los sobres (sobre todo cuando uno recién empieza con la app). y
que igualmente cuando se gasta plata de un sobre eso se descuente del total de la cuenta."*
- The top line is always **In your accounts** (the accounts' total): every spend visibly lowers it.
- A budget **fills** (envelopes hold money set aside) once anyone used Fill, or after "Fill envelopes (set money
  aside)" in the budget menu; "Stop filling envelopes" there turns it off (meta `fill`, shared with everyone).
- Filling: as above, plus the line "Not in an envelope yet" under the total, the Fill hint, Move money, pace.
- Not filling (a new budget): a monthly envelope is a spending limit: "X left of Y this month" (red when over), bar =
  spent / amount; yearly and goal envelopes show "Spent X this month". No Fill hint, no "Put it in envelopes now",
  no "Move between envelopes". Fill stays on the top line; using it turns filling on (Undo turns it off again).
