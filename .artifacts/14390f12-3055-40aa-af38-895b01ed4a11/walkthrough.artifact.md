# Walkthrough: Evidence Saving and Display Logic

Implemented the complete flow for capturing, saving, and displaying evidences in the app.

## Changes

### Data & Store Layer
#### [Evidencia.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/Evidencia.java)
- Created the data model class representing an evidence record (`dia`, `mes`, `anio`, `titulo`, `descripcion`, `Bitmap imagen`).

#### [EvidenciaStore.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/EvidenciaStore.java)
- Created a singleton-based storage utility maintaining an in-memory `List<Evidencia>` to persist saved evidences across activity transitions.

### Layout Layer
#### [item_evidencia.xml](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/res/layout/item_evidencia.xml)
- Updated layout from full-screen to a CardView item layout (`layout_height="wrap_content"`) containing an image view and text views for date, title, and description.

### UI & Presentation Layer
#### [EvidenciaAdapter.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/EvidenciaAdapter.java)
- Created a RecyclerView adapter to bind `Evidencia` items to `item_evidencia.xml`.

#### [EvidenciasActivity.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/EvidenciasActivity.java)
- Configured `RecyclerView` (`rvEvidencias`) with `LinearLayoutManager` and `EvidenciaAdapter` pulling data from `EvidenciaStore`.

#### [MainActivity.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/MainActivity.java)
- Implemented `btnGuardar` click listener:
  - Collects text input from `etDia`, `etMes`, `etAnio`, `etTitulo`, and `etDescripcion`.
  - Captures the preview bitmap from `imgEvidencia`.
  - Instantiates `Evidencia` and stores it in `EvidenciaStore`.
  - Displays a confirmation Toast: `"Evidencia guardada con éxito"`.
  - Resets all input fields and image view to default state.

## Verification Results

### Automated Tests
- Executed Gradle build (`app:assembleDebug`) -> **Build finished successfully.**
