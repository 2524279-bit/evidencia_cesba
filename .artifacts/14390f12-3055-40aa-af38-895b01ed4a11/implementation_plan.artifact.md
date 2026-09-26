# Implement Evidence Saving and Display Logic

Implement the "Guardar" button logic in `MainActivity.java`, persist evidences in a singleton store, and display them in `EvidenciasActivity.java` using a RecyclerView adapter and `item_evidencia.xml`.

## User Review Required

> [!IMPORTANT]
> `item_evidencia.xml` currently contains a full-screen layout rather than an item layout. We will update `item_evidencia.xml` to be a card-based item layout (`layout_height="wrap_content"`) suitable for list items in `RecyclerView`.

## Open Questions

- None. The requested requirements are clear and complete.

## Proposed Changes

### Data & Store
#### [NEW] [Evidencia.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/Evidencia.java)
- Data model class holding `dia`, `mes`, `anio`, `titulo`, `descripcion`, and `Bitmap` (or image reference).

#### [NEW] [EvidenciaStore.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/EvidenciaStore.java)
- Singleton/Static storage class maintaining a `List<Evidencia>` to persist saved evidences across activities.

### Layout
#### [MODIFY] [item_evidencia.xml](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/res/layout/item_evidencia.xml)
- Update layout to be an item card (`layout_height="wrap_content"`) with views for image, title, description, and date.

### MainActivity
#### [MODIFY] [MainActivity.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/MainActivity.java)
- Implement `btnGuardar` click listener:
  - Collect text from `etDia`, `etMes`, `etAnio`, `etTitulo`, `etDescripcion`.
  - Get captured bitmap from `imgEvidencia` (if available).
  - Create an `Evidencia` object and add it to `EvidenciaStore`.
  - Show a Toast message: "Evidencia guardada con éxito".
  - Clear form fields and reset image view.

### Adapter & EvidenciasActivity
#### [NEW] [EvidenciaAdapter.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/EvidenciaAdapter.java)
- RecyclerView Adapter to bind `Evidencia` items to `item_evidencia.xml`.

#### [MODIFY] [EvidenciasActivity.java](file:///C:/Users/mich0/AndroidStudioProjects/evidencia_cesba/app/src/main/java/com/example/evidencia_cesba/EvidenciasActivity.java)
- Initialize RecyclerView (`rvEvidencias`) with `EvidenciaAdapter` loading data from `EvidenciaStore`.

## Verification Plan

### Automated Tests
- Build project successfully using `gradle_build` (`app:assembleDebug`).

### Manual Verification
- Deploy app to emulator/device, fill out form in MainActivity, take a photo, click "Guardar", verify Toast message appears and fields clear, navigate to Evidencias screen via navigation drawer, and verify the saved evidence appears correctly in the list.
