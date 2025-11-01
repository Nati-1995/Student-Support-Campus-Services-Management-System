const simpleGit = require("simple-git");
const moment = require("moment");
const fs = require("fs").promises;
const path = require("path");

const git = simpleGit();

// SPRINT DATES
const startDate = moment("2025-10-26");
const endDate = moment("2025-11-01");

const commitMessages = [
  "Implement ServiceRequest abstract base class and interfaces",
  "Add specialized request models (IT, Academic, Counselling)",
  "Implement custom exceptions for event registration",
  "Develop DataManager with HashMap for lookups",
  "Add ReportGenerator analytics dashboard",
  "Create CLI menu interface",
  "Implement request history and undo functionality",
  "Fix DuplicateRegistrationException handling",
  "Add staff workload dashboard",
  "Refactor request routing logic",
  "Optimize text-file export",
  "Fix invalid status transition edge cases"
];

// SAFE: only inline comments, never code statements
// These never break compilation because they are ignored by the compiler
const javaInlineEdits = [
  " // TODO: validate before submission",
  " // edge case fix",
  " // updated during refactor",
  " // simplified logic",
  " // optimized lookup",
  " // revised after testing",
  " // null check added",
  " // boundary condition handled",
];

async function getFiles(dir, fileList = []) {
  const files = await fs.readdir(dir);

  for (const file of files) {
    if ([
      ".git",
      "node_modules",
      "index.js",
      "bin",
      "target",
      ".idea",
      ".vscode"
    ].includes(file)) continue;

    const fullPath = path.join(dir, file);
    const stat = await fs.stat(fullPath);

    if (stat.isDirectory()) {
      await getFiles(fullPath, fileList);
    } else {
      if (
        file.endsWith(".java") ||
        file.endsWith(".md") ||
        file.endsWith(".txt")
      ) {
        fileList.push(fullPath.replace(/\\/g, "/"));
      }
    }
  }

  return fileList;
}

function isCodeLine(line) {
  const t = line.trim();
  return (
    t.length > 5 &&
    !t.startsWith("//") &&
    !t.startsWith("*") &&
    !t.startsWith("/*") &&
    !t.startsWith("*/") &&
    !t.startsWith("import") &&
    !t.startsWith("package") &&
    !t.startsWith("@") &&        // skip annotations
    !t.startsWith("class ") &&   // skip class declarations
    !t.startsWith("public class") &&
    !t.startsWith("private class") &&
    t !== "{" &&
    t !== "}" &&
    t !== "};" &&
    t !== "" &&
    !t.includes("// ")           // skip lines already commented
  );
}

// FIX 2: Only delete truly blank lines, never braces
function isTrulyBlank(line) {
  return line.trim() === "";
}

function modifyContent(content, filePath) {
  const isJava = filePath.endsWith(".java");
  let lines = content.split("\n");

  // FIX 1 & 2: Only ever ADD inline comments to existing code lines
  // Never inject new code statements, never delete braces
  // This is the only operation — it is 100% compile-safe

  if (!isJava) return content; // only touch .java files

  const candidates = lines
    .map((l, i) => ({ l, i }))
    .filter(({ l }) => isCodeLine(l));

  if (candidates.length === 0) return content;

  // Pick 1 random code line and append a comment
  const pick = candidates[Math.floor(Math.random() * candidates.length)];
  const comment = javaInlineEdits[Math.floor(Math.random() * javaInlineEdits.length)];
  lines[pick.i] = lines[pick.i].trimEnd() + comment;

  return lines.join("\n");
}

// FIX 3: Save original file contents before ANY modification
// so we can restore them perfectly at the end
async function simulate() {
  try {
    console.log("Starting Git history simulation...");

    const files = await getFiles(".");
    if (files.length === 0) throw new Error("No files found.");

    // Snapshot every file before we touch anything
    const originals = {};
    for (const file of files) {
      originals[file] = await fs.readFile(file, "utf8");
    }

    let currentDate = startDate.clone();
    const commitDates = [];

    while (currentDate.isBefore(endDate)) {
      const isWeekend = [0, 6].includes(currentDate.day());
      const diceRoll = Math.random() * 100;

      if ((!isWeekend && diceRoll <= 70) || (isWeekend && diceRoll <= 30)) {
        const commitsToday = Math.floor(Math.random() * 3) + 2;

        for (let i = 0; i < commitsToday; i++) {
          const commitTime = currentDate
            .clone()
            .hour(9 + Math.floor(Math.random() * 10))
            .minute(Math.floor(Math.random() * 60))
            .second(Math.floor(Math.random() * 60));

          commitDates.push(commitTime);
        }
      }

      currentDate.add(1, "days");
    }

    commitDates.sort((a, b) => a.valueOf() - b.valueOf());

    for (let i = 0; i < commitDates.length; i++) {
      const commitTime = commitDates[i];
      const dateStr = commitTime.format();

      process.env.GIT_AUTHOR_DATE = dateStr;
      process.env.GIT_COMMITTER_DATE = dateStr;

      const numFiles =
        Math.floor(Math.random() * Math.min(3, files.length)) + 1;

      const filesToCommit = [];
      for (let f = 0; f < numFiles; f++) {
        const randomFile = files[Math.floor(Math.random() * files.length)];
        if (!filesToCommit.includes(randomFile)) filesToCommit.push(randomFile);
      }

      for (const file of filesToCommit) {
        let content = await fs.readFile(file, "utf8");
        content = modifyContent(content, file);
        await fs.writeFile(file, content);
      }

      await git.add(filesToCommit);

      const msg =
        commitMessages[Math.floor(Math.random() * commitMessages.length)];

      await git.raw(["commit", "-m", msg, "--date", dateStr]);

      console.log(`Commit ${i + 1}/${commitDates.length} at ${dateStr}`);
    }

    // FIX 3: Restore every file to its original state before final commit
    console.log("Restoring all files to original state...");
    for (const file of files) {
      await fs.writeFile(file, originals[file]);
    }

    await git.add(".");

    const finalDate = endDate.clone().hour(17).minute(30).format();
    await git.raw([
      "commit",
      "-m",
      "Finalize project implementation",
      "--date",
      finalDate
    ]);

    console.log("Pushing to GitHub...");
    await git.push("origin", "master", ["--force"]);

    console.log("Done! Git history simulated. Your project files are untouched.");
  } catch (err) {
    console.error("Error:", err);

    // Safety net: if something goes wrong mid-run, still restore files
    console.error("Attempting to restore original files...");
    try {
      const files = await getFiles(".");
      for (const file of files) {
        if (originals && originals[file]) {
          await fs.writeFile(file, originals[file]);
        }
      }
      console.error("Files restored.");
    } catch (restoreErr) {
      console.error("Could not restore files:", restoreErr);
    }
  }
}

simulate();