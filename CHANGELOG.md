# Project Include Hierarchy Changelog

## Unreleased

### Added

- `Navigate | Project Include Hierarchy` action with default shortcut `Ctrl+Alt+Shift+I`.
- Scope dropdown reusing built-in and custom IntelliJ scopes.
- Synthetic `All Files (Including Excluded)` scope for bypassing IDE scope checks.
- Tree and flat-list views for includees and includers.
- Name/path filter field that keeps parent context in tree mode.
- Right-click action to use a selected file as the new hierarchy root.
- Options for direct out-of-scope leaves, repeated includes, matched-file descendants, full paths, unique descendant counts, and background autoload.

### Fixed

- Kept descendant counts responsive for the unbounded all-files scope.
- Tree filtering now shows the full subtree under files that directly match the filter.