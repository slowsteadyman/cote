---
name: readme-update
description: 저장소의 git 커밋 로그를 바탕으로 README.md의 Log 섹션을 다시 만든다. 커밋마다 날짜/시각, 메시지, 변경된 파일로 가는 링크를 불렛 하나로 묶고, 문제 풀이/공부/스킬·환경 세 카테고리로 나눈다. 사용법 /readme-update
disable-model-invocation: true
---

# readme-update

git 커밋 로그를 README.md의 `## Log` 섹션으로 변환하는 스킬. 커밋 링크가 아니라 그 커밋이 건드린 실제 파일로 이동하는 링크를 건다.

## 순서

저장소 루트에서 실행한다.

1. 현재 브랜치가 `main`인지 확인한다. 아니면 멈추고 알린다.
2. 전체 커밋 로그를 최신순으로 가져온다 (해시, 날짜 `YYYY-MM-DD HH:MM`, 메시지, 변경된 파일 목록).

   ```bash
   git log --date=format:'%Y-%m-%d %H:%M' --pretty=format:'%H|%ad|%s' --reverse
   ```

   각 커밋의 변경 파일은 아래로 구한다.

   ```bash
   git show --name-only --pretty=format: <해시>
   ```

3. 커밋마다 불렛 하나를 만든다. 형식:

   ```
   - [`<날짜 시각>`](<링크 대상 파일>) <커밋 메시지 전체>
   ```

   - 날짜/시각 부분에 링크를 건다. 커밋 링크(GitHub URL)가 아니라 저장소 안의 실제 파일 경로(상대경로)로 링크한다.
   - 변경 파일이 하나면 그 파일로 링크한다.
   - 변경 파일이 여러 개면 코드/풀이 파일(`boj/`, 기타 문제 디렉토리의 `.java` 등) 우선, 없으면 가장 핵심적인 파일 하나를 골라서 링크한다 (예: 스킬 변경 커밋은 `.claude/skills/<스킬>/SKILL.md`).
   - 변경 파일이 없는 커밋(예: 빈 Initial commit)은 링크 없이 날짜만 \`코드\`로 표시한다.
4. 커밋을 다음 세 카테고리로 분류한다.
   - **문제 풀이**: 문제 디렉토리(`boj/` 등)의 풀이 파일(`.java` 등)을 건드린 커밋.
   - **틈새 공부**: `study-during-cote/` 폴더의 파일을 건드린 커밋.
   - **스킬, 환경 설정**: 그 외 전부 — `.claude/skills/`, `README.md`, `.gitignore`, 빈 Initial commit 등.

   변경 파일이 여러 카테고리에 걸치면, 그 커밋이 주로 하려는 일(문제 풀이 커밋이면 `.java` 쪽)을 기준으로 하나만 고른다.
5. 각 카테고리 안에서 최신이 위로 오도록 정렬한다. `README.md`의 `## Log` 섹션을 아래처럼 세 개의 `###` 소제목으로 교체한다. `## Log` 앞의 다른 내용(제목, 설명 등)은 그대로 둔다. `README.md`가 없으면 이 형식으로 새로 만든다.

   ```markdown
   # cote

   코딩 테스트 풀이 기록.

   ## Log

   ### 문제 풀이

   <불렛 리스트>

   ### 틈새 공부

   <불렛 리스트>

   ### 스킬, 환경 설정

   <불렛 리스트>
   ```

6. `README.md`가 변경됐으면 바로 커밋하고 `main`에 푸시한다. 다른 파일이 섞이지 않도록 경로를 지정한다.

   ```bash
   git add -- 'README.md'
   git commit -m 'readme: 커밋 로그 반영'
   git push origin main
   ```

   변경 사항이 없으면 커밋하지 않고 그대로 알린다.
