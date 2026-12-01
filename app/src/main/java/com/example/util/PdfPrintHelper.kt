package com.example.util

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.text.TextUtils
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.data.curriculum.ScheduleData
import com.example.domain.model.Batch
import com.example.domain.model.DiagramRole
import com.example.domain.model.GeneratedExamNote

object PdfPrintHelper {

    fun printSingleNote(context: Context, note: GeneratedExamNote) {
        val html = buildHtmlDocument(
            documentTitle = note.title,
            headerSubtitle = "${note.subject.fullName} • ${note.questionTypeLabel}",
            notes = listOf(note)
        )
        launchPrintJob(context, "MedPrep_${note.subject.code}_Note", html)
    }

    fun printRevisionBook(
        context: Context,
        notes: List<GeneratedExamNote>,
        batch: Batch,
        studentName: String = ""
    ) {
        if (notes.isEmpty()) return
        val practicals = ScheduleData.practicalSlotsForBatch(batch)
            .joinToString(" | ") { "${it.subject.shortName}: ${it.date.formatDdMm()}" }
        val studentPrefix = if (studentName.isNotBlank()) "$studentName • " else ""
        val html = buildHtmlDocument(
            documentTitle = "1st Internal Revision Book",
            headerSubtitle = "${studentPrefix}Batch ${batch.letter} • Practicals: $practicals",
            notes = notes
        )
        launchPrintJob(context, "MedPrep_Revision_Book_Batch_${batch.letter}", html)
    }

    private fun launchPrintJob(context: Context, jobName: String, html: String) {
        val webView = WebView(context)
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String?) {
                val printManager = context.getSystemService(Context.PRINT_SERVICE) as? PrintManager ?: return
                val adapter = view.createPrintDocumentAdapter(jobName)
                printManager.print(
                    jobName,
                    adapter,
                    PrintAttributes.Builder()
                        .setMediaSize(PrintAttributes.MediaSize.ISO_A4)
                        .build()
                )
            }
        }
        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
    }

    private fun roleHex(role: DiagramRole): String = when (role) {
        DiagramRole.CAUSE -> "#D64535"
        DiagramRole.MECHANISM -> "#3A57D6"
        DiagramRole.SIGN -> "#C97312"
        DiagramRole.TEST -> "#0E7C7B"
        DiagramRole.TREATMENT -> "#1B804F"
        DiagramRole.OUTCOME -> "#6B3FD6"
    }

    private fun buildHtmlDocument(
        documentTitle: String,
        headerSubtitle: String,
        notes: List<GeneratedExamNote>
    ): String {
        val bodyHtml = notes.joinToString("\n<hr class='note-sep'/>\n") { note ->
            val sectionsHtml = note.examSections.joinToString("\n") { sec ->
                val bullets = sec.bullets.joinToString("") { "<li>${esc(it)}</li>" }
                val keywords = if (sec.keywordsToUnderline.isNotEmpty()) {
                    "<p class='kw'><strong>Underline in exam:</strong> " +
                        sec.keywordsToUnderline.joinToString(", ") { "<u>${esc(it)}</u>" } +
                        "</p>"
                } else ""
                "<div class='sec'><h4>${esc(sec.heading)}</h4><ul>$bullets</ul>$keywords</div>"
            }

            val flowchartHtml = if (note.flowchartSteps.isNotEmpty()) {
                val boxes = note.flowchartSteps.joinToString("<div class='arrow'>&darr;</div>") { step ->
                    val col = roleHex(step.role)
                    "<div class='flow-box' style='border-left: 4px solid $col;'>" +
                        "<span class='pin' style='background:$col;'>${step.stepNumber}</span> " +
                        "<strong>${esc(step.title)}</strong> " +
                        "<span class='role-tag' style='color:$col;'>[${esc(step.role.label)}]</span>" +
                        (if (step.detail.isNotBlank()) "<div class='flow-detail'>${esc(step.detail)}</div>" else "") +
                        "</div>"
                }
                "<div class='sec'><h4>${esc(note.flowchartTitle)}</h4>$boxes</div>"
            } else {
                "<div class='sec'><h4>${esc(note.flowchartTitle)}</h4><pre>${esc(note.flowchartAscii)}</pre></div>"
            }

            val tableHtml = note.comparisonTable?.let { tbl ->
                val th = tbl.headers.joinToString("") { "<th>${esc(it)}</th>" }
                val rows = tbl.rows.joinToString("") { row ->
                    "<tr>" + row.joinToString("") { cell -> "<td>${esc(cell)}</td>" } + "</tr>"
                }
                "<div class='sec'><h4>${esc(tbl.title)}</h4><table><thead><tr>$th</tr></thead><tbody>$rows</tbody></table></div>"
            } ?: ""

            val diagramElementsHtml = note.visualDiagram?.let { vd ->
                val items = vd.elements.joinToString("") { el ->
                    val col = roleHex(el.role)
                    "<div class='diag-item'>" +
                        "<span class='pin' style='background:$col;'>${el.number}</span> " +
                        "<strong>${esc(el.label)}</strong>: ${esc(el.indication)}" +
                        "</div>"
                }
                "<p class='sub'>${esc(vd.subtitle)}</p>$items"
            } ?: ""

            val steps = note.diagramGuide.drawingSteps.joinToString("") { "<li>${esc(it)}</li>" }

            """
            <article class="note-card">
              <div class="badge">${esc(note.subject.shortName)} &bull; ${esc(note.questionTypeLabel)}</div>
              <h2>${esc(note.title)}</h2>
              <div class="explain"><strong>Simple Explanation:</strong> ${esc(note.simpleExplanation)}</div>
              $sectionsHtml
              $flowchartHtml
              $tableHtml
              <div class="sec">
                <h4>Labeled Diagram Guide: ${esc(note.diagramGuide.title)}</h4>
                $diagramElementsHtml
                <ol>$steps</ol>
              </div>
            </article>
            """.trimIndent()
        }

        return """
        <!DOCTYPE html>
        <html>
        <head>
          <meta charset="utf-8"/>
          <style>
            body { font-family: sans-serif; color: #1A1F1D; line-height: 1.5; padding: 18px; }
            header { border-bottom: 2px solid #1F5C52; padding-bottom: 10px; margin-bottom: 18px; }
            h1 { color: #1F5C52; font-size: 20px; margin: 0 0 4px 0; }
            .sub { color: #4A5550; font-size: 12px; margin: 4px 0; }
            .note-card { page-break-inside: avoid; margin-bottom: 24px; }
            .badge { display: inline-block; background: #D6EAE3; color: #0A2E28; padding: 3px 8px; border-radius: 6px; font-size: 11px; font-weight: bold; }
            h2 { font-size: 17px; margin: 8px 0; color: #102A25; }
            h4 { font-size: 14px; margin: 10px 0 6px 0; color: #1F5C52; }
            .explain { background: #EEF3F0; padding: 10px 12px; border-left: 4px solid #1F5C52; border-radius: 4px; font-size: 13px; margin-bottom: 10px; }
            ul, ol { margin: 4px 0 8px 18px; padding: 0; font-size: 13px; }
            li { margin-bottom: 3px; }
            .kw { font-size: 12px; color: #3D1F00; margin: 4px 0 8px 0; }
            .flow-box { background: #F8F7F2; border: 1px solid #DCD9CE; padding: 7px 10px; border-radius: 6px; font-size: 12px; }
            .flow-detail { color: #474E4A; font-size: 11px; margin-top: 2px; }
            .arrow { text-align: center; font-size: 14px; font-weight: bold; color: #1F5C52; margin: 2px 0; }
            .pin { display: inline-block; width: 18px; height: 18px; line-height: 18px; text-align: center; color: #fff; border-radius: 50%; font-size: 11px; font-weight: bold; }
            .role-tag { font-size: 10px; font-weight: bold; }
            .diag-item { background: #F8F7F2; padding: 5px 8px; margin: 4px 0; border-radius: 6px; font-size: 12px; }
            pre { background: #F4F2EC; border: 1px solid #D8D4C8; padding: 10px; border-radius: 6px; font-family: monospace; font-size: 11px; white-space: pre; overflow-x: auto; }
            table { width: 100%; border-collapse: collapse; font-size: 12px; margin: 6px 0; }
            th, td { border: 1px solid #C9C6BC; padding: 6px 8px; text-align: left; }
            th { background: #EEF3F0; color: #102A25; }
            .note-sep { border: 0; border-top: 1px dashed #C9C6BC; margin: 20px 0; }
          </style>
        </head>
        <body>
          <header>
            <h1>${esc(documentTitle)}</h1>
            <div class="sub">${esc(headerSubtitle)}</div>
          </header>
          $bodyHtml
        </body>
        </html>
        """.trimIndent()
    }

    private fun esc(text: String): String = TextUtils.htmlEncode(text)
}
