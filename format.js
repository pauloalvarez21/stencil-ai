const { execSync } = require('child_process');
const fs = require('fs');

const run = (cmd) => {
  console.log(`▶ ${cmd}`);
  execSync(cmd, { stdio: 'inherit' });
};

if (fs.existsSync('package.json')) {
  console.log('🟢 Node/TS detectado');
  run('npx prettier --write .');
} else if (fs.existsSync('pom.xml')) {
  console.log('☕ Java Maven detectado');
  run('mvn spotless:apply');
} else if (fs.existsSync('build.gradle') || fs.existsSync('build.gradle.kts')) {
  console.log('☕ Java Gradle detectado');
  run(process.platform === 'win32' ? 'gradlew spotlessApply' : './gradlew spotlessApply');
} else if (fs.existsSync('requirements.txt') || fs.existsSync('pyproject.toml')) {
  console.log('🐍 Python detectado');
  run('ruff format .');
} else {
  console.log('⚠️  Proyecto no reconocido');
}
