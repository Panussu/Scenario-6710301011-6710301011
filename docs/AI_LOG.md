# AI_LOG

| Date | Who | Tool | What it produced | How it was verified | Kept or rejected |
|---|---|---|---|---|---|
| 2026-11-25 ถึง 2026-11-30 | Panussu | Codex | ร่างข้อกำหนดและผลตรวจเบื้องต้นจาก intent (`docs/ai/l3-draft.md`), เขียน Gherkin (`movie_filter.feature`, `movie_sort.feature`) และ Java step definitions (`MovieSteps.java`) รวมถึงแก้รูปแบบโค้ดตาม Checkstyle และรันตรวจผล | คู่แยกตรวจร่างทุกบรรทัดเทียบกับ `docs/intent/movie-filter.md` และเกณฑ์ SMART ยืนยันคำตอบกับ customer proxy ใน Issue #1 พร้อมตรวจ diff และรัน `.\mvnw.cmd -B verify` ซ้ำก่อน merge | เก็บบางส่วนสำหรับร่าง (แก้ 2 · ตัด 1 · เก็บ 2) และเก็บโค้ดหลังตรวจผ่าน 19 ข้อ |
| 2026-11-30 | Peerapat-Aka | Gemini | ช่วยเกลาภาษาสรุปผลตรวจใน `docs/ai/l3-review.md` และช่วยเช็กขั้นตอนเปิด PR #3 กับแนวทางตอบคำถาม review | ตรวจเนื้อหาเทียบคำตอบ customer proxy ใน Issue #1 รัน `.\mvnw.cmd -B verify` เอง (ผ่าน 19 ข้อ, 0 Checkstyle) และให้ Panussu ตรวจ Approve | เก็บหลังปรับแก้เอง |
| 2026-12-08 | Peerapat-Aka | Gemini | ช่วยจัดโครงร่างเอกสาร `docs/L3.md` ตามใบงาน และช่วยจัดทำภาพร่างดิจิทัลบัตร story กับ Lo-Fi (`docs/lofi/rp-stories.jpg`, `rp-filter.jpg`) | คู่ตรวจแก้ข้อความ reflection และตรวจเช็กภาพทุกหน้าจอให้ตรงกับบัตรที่ยืนยันแล้ว พร้อมรัน `.\mvnw.cmd -B verify` | เก็บหลังตรวจแก้ (รอเติมลิงก์ทีม) |
