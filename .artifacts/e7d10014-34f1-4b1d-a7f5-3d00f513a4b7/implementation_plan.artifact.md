# Fix Resource Errors and Build Failures

I will fix the resource errors that are preventing the app from building.

## Proposed Changes

### [Component Name] Layout Fixes

#### [MODIFY] [activity_login.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/layout/activity_login.xml)
- Change `android:layout_marginTop="auto"` to `android:layout_marginTop="32dp"` and add a `Space` with `layout_weight="1"` to push the footer to the bottom.

#### [MODIFY] [fragment_home.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/layout/fragment_home.xml)
- Remove `android:justifyContent="space-between"` as it's not supported in `LinearLayout`.

#### [MODIFY] [activity_support_request.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/layout/activity_support_request.xml)
- Change `@drawable/edittext_background` to `@drawable/edit_text_background` for consistency.

#### [MODIFY] [activity_completion.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/layout/activity_completion.xml), [fragment_profile.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/layout/fragment_profile.xml), [item_history.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/layout/item_history.xml)
- Replace private `@android:drawable/ic_menu_build` with public `@android:drawable/ic_menu_preferences` or a suitable alternative.

### [Component Name] Drawable Resources

#### [NEW] [edit_text_background.xml](file:///C:/AutoAssist-Complete-Project/android/app/src/main/res/drawable/edit_text_background.xml)
Create a rounded rectangle background for input fields.

## Verification Plan

### Automated Tests
- Run `gradle_build` (specifically `assembleDebug`) to verify that all resource linking errors are resolved.

### Manual Verification
- Verify the layout appearance in the IDE's layout preview (if possible).
