# BED-COM-07-22 &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; WONGANI MALIVENJI

# FAMILY PLANNING PROJECT &nbsp;TEST SPECIFICATION AND TEST CASES
### *Mobile Applications Development Project – 4th Year Test Design Submission*

---

## 1. Project Information

| Field | Details |
| :--- | :--- |
| **Student Name** | Wongani Malivenji |
| **Student ID** | BED-COM-07-22 |
| **Application Name** | Family Planning Application: A Native Android Collaborative Goal and Task Management System for Families |
| **Target Platform** | Android 14 / Android Studio |
| **Date** | 26/10/2026 |
| **Template Version** | v1.0 |

---

## 2. Test Cases

### Test Case 1: Successful Administrator Login

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_AUTH_001** |
| **Description** | Verify that a registered Family Administrator can successfully log in using their profile selection and valid PIN. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | The application is installed, the Room database is pre-populated with administrator profile data, and the account status is approved (`isApproved = true`). |
| **Test Data** | Selected Profile: Wongani Malivenji (Father) [Admin]<br>Password / PIN: `1234` |
| **Test Steps** | 1. Launch the Family Planning application.<br>2. On the Sign In screen, tap the "Family Member" dropdown menu.<br>3. Select "Wongani Malivenji (Father) [Admin]".<br>4. Enter the default PIN `1234` in the Password / PIN field.<br>5. Tap the "Sign In as Administrator" button. |
| **Expected Result** | The user is authenticated and navigated to the Family Planner dashboard with full Administrator privileges (access to "Create Plan" floating action button, "Add Member", "Pending Approvals", and task valuation features). |
| **Post-conditions** | An active session is established with `currentUser` set to Wongani Malivenji (`isAdmin = true`), and the user remains logged in. |
| **Status** | Pass |

---

### Test Case 2: Successful Family Member Login

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_AUTH_002** |
| **Description** | Verify that a regular family member can successfully log in with their assigned profile and valid PIN. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | The application is installed and pre-populated with active member profiles (e.g. Tione Malivenji). |
| **Test Data** | Selected Profile: Tione Malivenji (Son) [Member]<br>Password / PIN: `1234` |
| **Test Steps** | 1. Launch the Family Planning application.<br>2. Tap the "Family Member" dropdown selector.<br>3. Select "Tione Malivenji (Son) [Member]".<br>4. Enter the correct PIN `1234` in the password field.<br>5. Tap the "Sign In as Member" button. |
| **Expected Result** | The user is authenticated and navigated to the dashboard in Member mode (can view family plans, open "My Responsibilities", update assigned tasks, and participate in family chat, but cannot create plans or approve new members). |
| **Post-conditions** | An active session is established with `currentUser` set to Tione Malivenji (`isAdmin = false`), and the user remains logged in. |
| **Status** | Pass |

---

### Test Case 3: Login with Invalid Password / PIN

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_AUTH_003** |
| **Description** | Verify that login is blocked and an appropriate error message is displayed when an incorrect PIN is entered. |
| **Test Type** | Negative |
| **Priority** | High |
| **Prerequisites** | The application is installed and the Login screen is displayed. |
| **Test Data** | Selected Profile: Wongani Malivenji (Admin)<br>Password / PIN: `9999` *(invalid)* |
| **Test Steps** | 1. Open the Login screen.<br>2. Select "Wongani Malivenji (Father) [Admin]" from the profile menu.<br>3. Enter an incorrect PIN `9999` in the Password field.<br>4. Tap the "Sign In as Administrator" button. |
| **Expected Result** | Authentication fails. The error message *"Incorrect password. Default PIN is 1234."* is displayed in red below the input field. The user remains on the Login screen. |
| **Post-conditions** | No user session is created (`isLoggedIn` remains false), and access to the main dashboard is denied. |
| **Status** | Pass |

---

### Test Case 4: Login Blocked for Unapproved Account

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_AUTH_004** |
| **Description** | Verify that login is prohibited for a user account that has submitted registration but has not yet been approved by the Administrator. |
| **Test Type** | Negative |
| **Priority** | High |
| **Prerequisites** | A new member has submitted a sign-up request with approval status `isApproved = false`. |
| **Test Data** | Selected Profile: Kondwani Phiri (Uncle) [Pending Approval]<br>Password / PIN: `1234` |
| **Test Steps** | 1. Launch the application to open the Login screen.<br>2. Select the unapproved user "Kondwani Phiri" from the dropdown.<br>3. Enter password `1234`.<br>4. Tap the "Sign In as Member" button. |
| **Expected Result** | Access is blocked. The error banner *"⏳ Account Pending Approval. An Administrator must approve your registration before you can log in."* is displayed. |
| **Post-conditions** | No authentication session is initiated; user remains strictly on the Login screen until approved. |
| **Status** | Pass |

---

### Test Case 5: Successful User Registration (Sign-Up)

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_AUTH_005** |
| **Description** | Verify that a new family member can submit an account registration request with personal details and profile picture. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | Application is open on the Login screen and device storage/camera permissions are granted. |
| **Test Data** | Full Name: `Kondwani Phiri`<br>Relationship: `Uncle`<br>Role: `Family Member`<br>Phone: `+265 999 888 777`<br>Password: `pass1234`<br>Confirm Password: `pass1234`<br>Photo: Selected via camera or gallery picker |
| **Test Steps** | 1. On the Login screen, tap the "Sign Up" button.<br>2. Tap "Upload Photo (Camera/Gallery)" and capture or choose an avatar image.<br>3. Enter `Kondwani Phiri` in the Full Name field.<br>4. Select `Uncle` from the Relationship dropdown.<br>5. Select `Family Member` from the Account Role dropdown.<br>6. Enter `+265 999 888 777` in the Phone field.<br>7. Enter `pass1234` into both Password and Confirm Password fields.<br>8. Tap the "Submit Sign-Up Request" button. |
| **Expected Result** | A confirmation dialog *"Registration Submitted! ⏳"* appears informing the user that their request requires Administrator approval. The account record is saved in SQLite with `isApproved = false`. |
| **Post-conditions** | The member record is queued in `pendingMembers` waiting for Admin approval. Tapping "Return to Sign In" navigates back to the Login screen. |
| **Status** | Pass |

---

### Test Case 6: Registration with Missing Required Fields or Password Mismatch

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_AUTH_006** |
| **Description** | Verify that sign-up submission is rejected when the full name is missing, password is shorter than 4 characters, or passwords do not match. |
| **Test Type** | Negative |
| **Priority** | Medium |
| **Prerequisites** | The application is open on the Create Family Account (Sign-Up) screen. |
| **Test Data** | Full Name: *(empty)*<br>Password: `123`<br>Confirm Password: `456` |
| **Test Steps** | 1. Open the Sign-Up screen.<br>2. Leave the Full Name field blank.<br>3. Enter `123` in Password and `456` in Confirm Password.<br>4. Tap "Submit Sign-Up Request". |
| **Expected Result** | Validation blocks submission. The error message *"Please enter your full name."* is displayed. If name is supplied, the error *"Password must be at least 4 characters."* or *"Passwords do not match."* is displayed. |
| **Post-conditions** | No member record is written to the database; the user remains on the Sign-Up screen with entered inputs preserved. |
| **Status** | Pass |

---

### Test Case 7: Successful Creation of Family Plan by Administrator

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_PLAN_001** |
| **Description** | Verify that a logged-in Administrator can create a new family plan with title, category, description, and target date. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | Administrator is logged in (Wongani Malivenji) and the Plans List screen is active. |
| **Test Data** | Plan Name: `Solar Power Installation`<br>Plan Category: `Housing`<br>Short Description: `Install 5kVA solar inverter and battery backup system at the family home.`<br>Target Date: `2026-11-30` |
| **Test Steps** | 1. Open the Plans screen as Administrator.<br>2. Tap the floating action button "+ Create Plan".<br>3. Enter `Solar Power Installation` in the Plan Name field.<br>4. Select `Housing` from the Plan Category dropdown.<br>5. Enter the description in the Short Description field.<br>6. Set the target date to `2026-11-30`.<br>7. Tap the "Save Plan" button. |
| **Expected Result** | The dialog closes, the plan is persisted in the database with status `PENDING`, and it appears immediately in the Plans list with a "Housing" category badge and a 0% progress bar. |
| **Post-conditions** | A new record is added to the `family_plans` table, and the total plan count increments by 1. |
| **Status** | Pass |

---

### Test Case 8: Plan Creation Blocked with Missing Required Title

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_PLAN_002** |
| **Description** | Verify that plan creation is blocked when the required Plan Name field is left empty. |
| **Test Type** | Negative |
| **Priority** | Medium |
| **Prerequisites** | Administrator is logged in and the "Create Family Plan" dialog is open. |
| **Test Data** | Plan Name: *(empty)*<br>Plan Category: `Business`<br>Short Description: `Commercial poultry farming.`<br>Target Date: `2026-12-31` |
| **Test Steps** | 1. Open the "Create Family Plan" dialog.<br>2. Leave the "Plan Name *" field empty.<br>3. Fill in the description and target date.<br>4. Tap the "Save Plan" button. |
| **Expected Result** | The dialog remains open. The Plan Name text field is highlighted in red error state with the supporting text *"Plan name is required"*. No plan is saved. |
| **Post-conditions** | The database remains unmodified, and the owner stays on the dialog to correct the input. |
| **Status** | Pass |

---

### Test Case 9: Successful Plan Filtering and Keyword Search

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_SEARCH_001** |
| **Description** | Verify that users can filter plans by status (All, Ongoing, Pending, Completed) and search plans by title, description, or category keyword. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | User is logged in, and plans in various statuses (Housing, Education, Business, Event) exist in the database. |
| **Test Data** | Filter Chip: `Ongoing Plans`<br>Search Query: `House` |
| **Test Steps** | 1. Navigate to the Plans screen.<br>2. Tap the "Ongoing Plans" filter chip.<br>3. Verify that only plans with status `IN_PROGRESS` are shown.<br>4. Enter `House` in the search bar at the top of the screen.<br>5. Observe the filtered plans list. |
| **Expected Result** | The list updates dynamically in real-time, displaying only ongoing plans matching the query "House" (e.g. *"Building a Family House"*). Unrelated and non-matching plans are hidden. |
| **Post-conditions** | The active filter chip and search query are preserved in ViewModel state. |
| **Status** | Pass |

---

### Test Case 10: Plan Search with No Matching Results

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_SEARCH_002** |
| **Description** | Verify that the application displays a clean empty-state message when a search query returns no matching plans. |
| **Test Type** | Negative |
| **Priority** | Low |
| **Prerequisites** | User is logged in and on the Plans screen. |
| **Test Data** | Search Query: `NonExistentGoalXYZ` |
| **Test Steps** | 1. Tap the search input field on the Plans screen.<br>2. Type `NonExistentGoalXYZ`.<br>3. View the search results display area. |
| **Expected Result** | No plan cards are displayed. An empty state indicator and informative message are displayed indicating that no family plans match the search criteria. |
| **Post-conditions** | Tapping the clear icon (X) removes the query and immediately restores all family plans. |
| **Status** | Pass |

---

### Test Case 11: Successful Task Creation and Assignment to Family Member

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_TASK_001** |
| **Description** | Verify that an Administrator can add a new task to a plan, assign it to a family member, set a deadline, and create target checklist items. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | Administrator is logged in and viewing the Plan Details of an active plan (*"Building a Family House"*). |
| **Test Data** | Task Title: `Install Solar Water Heater`<br>Assigned Responsibility: `Tione Malivenji (Son)`<br>Deadline: `2026-11-20`<br>Target Checklist Items:<br>`- Procure 200L solar tank`<br>`- Mount rooftop collector brackets`<br>`- Connect plumbing piping to bathrooms`<br>Description: `Coordinate with certified plumber.` |
| **Test Steps** | 1. Open *"Building a Family House"* from the Plans list.<br>2. Tap the floating action button "+ Add Task".<br>3. Enter `Install Solar Water Heater` in the Task Title field.<br>4. Select `Tione Malivenji (Son - MEMBER)` from the assigned member dropdown.<br>5. Enter the target checklist items (one per line).<br>6. Set the deadline date to `2026-11-20`.<br>7. Enter instructions in the Description field and tap "Add Task". |
| **Expected Result** | The dialog closes. The task is created with status `PENDING`, assigned to Tione Malivenji, and displayed in the plan's task list with 3 target checklist items and an orange "Pending" badge. |
| **Post-conditions** | A new `PlanTask` record is stored in Room linked to the parent plan ID. |
| **Status** | Pass |

---

### Test Case 12: Task Creation Blocked with Missing Title

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_TASK_002** |
| **Description** | Verify that adding a task is blocked when the Task Title field is left blank. |
| **Test Type** | Negative |
| **Priority** | Medium |
| **Prerequisites** | Administrator is on the "Add Task to Plan" dialog. |
| **Test Data** | Task Title: *(empty)*<br>Assigned Member: `Limbani Malivenji`<br>Deadline: `2026-10-30` |
| **Test Steps** | 1. Open the "Add Task to Plan" dialog.<br>2. Leave the Task Title field blank.<br>3. Select an assigned member and deadline.<br>4. Tap the "Add Task" button. |
| **Expected Result** | The task is not submitted. The text field highlights in error with supporting text *"Task title is required"*. The dialog remains open. |
| **Post-conditions** | No invalid or empty task record is inserted into the database. |
| **Status** | Pass |

---

### Test Case 13: Member Task Progress Update with Targets and Photo Evidence

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_TASK_003** |
| **Description** | Verify that an assigned family member can update task status, tick completed checklist targets, record custom work done, and attach photo evidence. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | Family member (Tione Malivenji) is logged in and has an assigned task with checklist targets. |
| **Test Data** | Task: `Procure 120 bags of cement and gravel`<br>Status: `In Progress`<br>Completed Targets Checked: `120 Cement bags` and `Transport arrangement`<br>Custom Work Done: `Secured discounted bulk rate and arranged dry on-site storage.`<br>Photo Evidence: Image captured via camera / gallery<br>Notes: `Cement delivered on site; gravel delivery expected tomorrow.` |
| **Test Steps** | 1. Log in as Tione Malivenji and tap the "My Tasks" bottom navigation tab.<br>2. Locate the assigned task and tap "Update Progress".<br>3. Change the Task Status dropdown to "In Progress".<br>4. Check the checkboxes next to completed target items.<br>5. Enter details in the "Additional Custom Work Done" field.<br>6. Tap "Upload Photo (Camera/Gallery)" and attach photo evidence.<br>7. Enter notes in General Report and tap "Save Progress & Notify Admin". |
| **Expected Result** | The dialog closes and changes are saved. The task card updates to reflect completed targets, displays the attached photo thumbnail, and sets a review flag badge (`needsAdminReview = true`). |
| **Post-conditions** | The `plan_tasks` record is updated in the database with new status, target strings, photo URI, custom notes, and `needsAdminReview = true`. |
| **Status** | Pass |

---

### Test Case 14: Administrator Task Valuation and Work Rating

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_ADMIN_001** |
| **Description** | Verify that an Administrator can review submitted progress, inspect uploaded photo evidence, and officially value the task completion percentage. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | Administrator is logged in and a task has been flagged with submitted member work (`needsAdminReview = true`). |
| **Test Data** | Task: `Complete foundation concrete and ground slab`<br>Admin Valuation Slider: `85%` |
| **Test Steps** | 1. Log in as Administrator (Wongani Malivenji).<br>2. Open the Plan Details containing the task under review.<br>3. Tap the "Value Work" button on the task card.<br>4. Inspect the member's photo evidence, completed checklist items, and reported custom work.<br>5. Move the valuation slider to 85%.<br>6. Tap "Approve & Save Percentage". |
| **Expected Result** | The valuation is confirmed. The task's effective progress is updated to 85% (`adminValuedPercentage = 85`), and the parent plan's overall progress bar recalculates accordingly. |
| **Post-conditions** | `adminValuedPercentage` is persisted in the database, and the review badge is cleared. |
| **Status** | Pass |

---

### Test Case 15: Administrator Dispatch of Task Reminder

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_ADMIN_002** |
| **Description** | Verify that an Administrator can dispatch a targeted reminder message to the family member responsible for a task. |
| **Test Type** | Positive |
| **Priority** | Medium |
| **Prerequisites** | Administrator is logged in and viewing an ongoing or pending task. |
| **Test Data** | Task: `Collect university semester fee invoices`<br>Assigned Member: `Tione Malivenji`<br>Reminder Message: `Please submit the stamped bank deposit receipt before Friday 3 PM.` |
| **Test Steps** | 1. Open the plan containing the task.<br>2. Tap the reminder bell icon on the task card.<br>3. In the "Remind Task Taker" dialog, type the custom reminder message.<br>4. Tap "Send Reminder". |
| **Expected Result** | The reminder is sent. A confirmation timestamp (e.g. *"Sent 14:30, Oct 26"*) and the reminder banner appear on the task card, visible to the member in their "My Tasks" screen. |
| **Post-conditions** | `lastReminderMessage` and `lastReminderTime` are updated on the task record in SQLite. |
| **Status** | Pass |

---

### Test Case 16: Administrator Approval of Pending Member Account

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_ADMIN_003** |
| **Description** | Verify that an Administrator can review and approve a pending family member account registration. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | Administrator is logged in and at least one pending registration exists in `pendingMembers`. |
| **Test Data** | Pending Member: `Kondwani Phiri` (Uncle - Member) |
| **Test Steps** | 1. Log in as Administrator.<br>2. On the Family Roster screen or Top Bar, tap the "Pending Approvals" badge.<br>3. In the "Pending Account Approvals" dialog, locate "Kondwani Phiri".<br>4. Verify the applicant's name, relation, and phone.<br>5. Tap the green "Approve" button. |
| **Expected Result** | The applicant is removed from the pending list and added to the active family roster. Kondwani Phiri can now successfully log in with his registered PIN. |
| **Post-conditions** | In `family_members`, `isApproved` is updated to `true`. |
| **Status** | Pass |

---

### Test Case 17: Administrator Rejection of Pending Member Account

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_ADMIN_004** |
| **Description** | Verify that an Administrator can reject and delete an unauthorized or invalid sign-up request. |
| **Test Type** | Negative |
| **Priority** | Medium |
| **Prerequisites** | Administrator is logged in and an unwanted sign-up request is waiting in `pendingMembers`. |
| **Test Data** | Pending Member: `Unknown Guest` |
| **Test Steps** | 1. Open the "Pending Account Approvals" dialog as Administrator.<br>2. Locate the unwanted registration request.<br>3. Tap the red "Reject" button. |
| **Expected Result** | The registration is rejected and removed from the queue. The record is permanently deleted from the database, preventing unauthorized access. |
| **Post-conditions** | The record is purged from `family_members`. |
| **Status** | Pass |

---

### Test Case 18: Family Group Communication and Real-Time Chat Messaging

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_COMM_001** |
| **Description** | Verify that family members and administrators can exchange real-time messages in the Family Group Chat. |
| **Test Type** | Positive |
| **Priority** | High |
| **Prerequisites** | User is logged in to the application. |
| **Test Data** | Sender: `Wongani Malivenji`<br>Message Text: `Family meeting scheduled for Sunday 4 PM to review house construction progress.` |
| **Test Steps** | 1. From the top application bar, tap the group chat icon.<br>2. In the "Malivenji Family Group Chat" dialog, view the message history.<br>3. Tap the text input box at the bottom and type the test message.<br>4. Tap the "Send" button. |
| **Expected Result** | The message is posted immediately. It appears as an outgoing chat bubble with the sender's name ("Wongani Malivenji"), avatar, message body, and current timestamp. |
| **Post-conditions** | The message is saved to the `chat_messages` table and is visible to all family members opening the chat. |
| **Status** | Pass |

---

### Test Case 19: Completed Plans Archival and Historical Progress Review

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_ARCH_001** |
| **Description** | Verify that completed plans (all tasks completed, 100% progress) are automatically archived and accessible under the Archive tab. |
| **Test Type** | Positive |
| **Priority** | Medium |
| **Prerequisites** | User is logged in and at least one completed plan exists in the database (*"Organizing Annual Family Reunion"*). |
| **Test Data** | Plan: `Organizing Annual Family Reunion`<br>Status: `COMPLETED` (2/2 tasks completed) |
| **Test Steps** | 1. Tap the "Archive" (Completed Plans) icon on the bottom navigation bar.<br>2. View the list of archived family plans.<br>3. Tap on "Organizing Annual Family Reunion". |
| **Expected Result** | The screen displays the completed plan with a green 100% progress bar and completed status badge. Tapping it opens the Plan Details screen showing the full task history. |
| **Post-conditions** | Active ongoing plans remain uncluttered while historical plans are safely retained. |
| **Status** | Pass |

---

### Test Case 20: Administrator Plan Deletion with Cascading Tasks Cleanup

| Field | Details |
| :--- | :--- |
| **Test Case ID** | **FP_PLAN_003** |
| **Description** | Verify that an Administrator can delete a family plan, and all child tasks linked to that plan are cascade deleted. |
| **Test Type** | Positive |
| **Priority** | Medium |
| **Prerequisites** | Administrator is logged in and viewing the Plan Details of a plan with child tasks. |
| **Test Data** | Target Plan: `Test Sample Plan` (containing 2 child tasks) |
| **Test Steps** | 1. Open the target plan in Plan Details.<br>2. Tap the delete icon (trash can) in the top app bar.<br>3. In the "Delete Plan?" confirmation dialog, tap "Delete". |
| **Expected Result** | The plan is deleted, the user is navigated back to the Plans list, and the plan card is no longer shown. All associated child tasks are deleted via Room SQLite foreign key cascade. |
| **Post-conditions** | The plan is removed from `family_plans`, and its tasks are removed from `plan_tasks`. |
| **Status** | Pass |
