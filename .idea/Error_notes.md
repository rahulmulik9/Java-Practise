# How to Write Error Notes

A short, consistent format for logging bugs hit while building the project. Keep each note small — enough to remember the lesson, not a full essay.

> **Note to Claude:** Only write/add an entry to this guide when the learner explicitly asks for it (e.g. "add error note", "add this to the guide", "give me error notes"). Do not add one automatically every time an error is reported and fixed. When asked, always use the exact template format below.

## Template

```markdown
**Mistake: <short title of the error, quote the exception if there is one>**
 
* **Error:** <one line — what broke, from the user's/API's point of view>
 
```<language>
<the fix, as a small code snippet — just the relevant part>
```

* **Why it happened:**
    1. <step 1 of the cause>
    2. <step 2>
    3. ...
       n. <the actual failure — what error was thrown and why>
* **Fix:** <one or two lines — what was changed and why it solves it>
```
 
## Rules for filling it in
 
- **Title** starts with `Mistake:` and names the exception or the symptom, in backticks if it's a class/error name.
- **Error** is one line, plain language — what the person testing it would have seen.
- **Code** is only the fix, not the whole file — just enough to show what changed.
- **Why it happened** is numbered, cause → effect, ending at the actual exception. Written so someone with no context can follow it top to bottom.
- **Fix** is one or two lines: what was added/changed, and why that specific fix solves it (not just "added annotation").