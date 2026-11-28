package app.onlyplay.ui.browser.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.onlyplay.domain.media.model.Video
import app.onlyplay.ui.theme.AlertDialog
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** MX Player style "File" info pop-up: name, location, size and date, one OK button. */
@Composable
fun FileInfoDialog(
  name: String,
  path: String,
  sizeBytes: Long,
  dateMillis: Long,
  onDismiss: () -> Unit,
) {
  val size =
    if (sizeBytes >= 1024 * 1024) {
      "${sizeBytes / (1024 * 1024)} MB (${NumberFormat.getIntegerInstance(Locale.US).format(sizeBytes)} bytes)"
    } else {
      "${NumberFormat.getIntegerInstance(Locale.US).format(sizeBytes)} bytes"
    }
  val date =
    if (dateMillis > 0) {
      SimpleDateFormat("d MMMM yyyy 'at' h:mm a", Locale.getDefault()).format(Date(dateMillis)).replace("AM", "am").replace("PM", "pm")
    } else {
      ""
    }

  AlertDialog(
    onDismissRequest = onDismiss,
    title = {
      Text(name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
    },
    text = {
      Column(Modifier.verticalScroll(rememberScrollState())) {
        Text("File", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
        InfoRow("File", name)
        InfoRow("Location", path.substringBeforeLast('/', ""))
        InfoRow("Size", size)
        if (date.isNotEmpty()) InfoRow("Date", date)
      }
    },
    confirmButton = { TextButton(onClick = onDismiss) { Text("Okay", fontWeight = FontWeight.Bold) } },
  )
}

@Composable
fun VideoInfoDialog(
  video: Video,
  onDismiss: () -> Unit,
) = FileInfoDialog(video.displayName, video.path, video.size, video.dateModified * 1000, onDismiss)

@Composable
private fun InfoRow(
  label: String,
  value: String,
) {
  Row(Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
    Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.width(88.dp))
    Text(value, color = MaterialTheme.colorScheme.onSurface)
  }
}
