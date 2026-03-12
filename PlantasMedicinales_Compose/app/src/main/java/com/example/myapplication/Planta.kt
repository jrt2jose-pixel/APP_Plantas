package com.example.myapplication

data class Planta(
    val id: Int,
    val nombreComun: String,
    val nombreCientifico: String,
    val categoria: String,
    val descripcion: String,
    val beneficios: List<String>,
    val formaDeUso: String,
    val contraindicaciones: String,
    val imagenRes: Int,
    var esFavorita: Boolean = false
)

// 10 plantas con datos completos
// imagenRes se actualizará cuando agregues las imágenes
val plantasData = listOf(
    Planta(
        id = 1,
        nombreComun = "Manzanilla",
        nombreCientifico = "Matricaria chamomilla",
        categoria = "Relajante",
        descripcion = "La manzanilla es una de las hierbas medicinales más antiguas conocidas por la humanidad. Es una planta herbácea anual apreciada por sus pequeñas flores similares a margaritas que desprenden un aroma dulce y relajante.",
        beneficios = listOf("Calma la digestión y reduce gases", "Propiedades anti-inflamatorias", "Reduce la ansiedad y mejora el sueño"),
        formaDeUso = "Infusión de flores secas, añadir agua hirviendo y dejar reposar tapado por 10 minutos antes de colar.",
        contraindicaciones = "Evitar durante el embarazo y el periodo de lactancia sin previa consulta médica. Puede causar reacciones alérgicas en personas sensibles.",
        imagenRes = R.drawable.manzanilla
    ),
    Planta(
        id = 2,
        nombreComun = "Lavanda",
        nombreCientifico = "Lavandula angustifolia",
        categoria = "Relajante",
        descripcion = "La lavanda es conocida mundialmente por su inconfundible aroma. Es una planta perenne originaria del Mediterráneo, ampliamente utilizada en aromaterapia y medicina natural.",
        beneficios = listOf("Reduce el estrés y la ansiedad", "Mejora la calidad del sueño", "Alivia dolores de cabeza y migrañas"),
        formaDeUso = "Aromaterapia con aceite esencial o infusión suave con flores secas. También en almohadas aromáticas.",
        contraindicaciones = "No ingerir aceite esencial puro. Evitar en niños menores de 2 años y embarazadas sin consulta médica.",
        imagenRes = R.drawable.lavanda
    ),
    Planta(
        id = 3,
        nombreComun = "Equinácea",
        nombreCientifico = "Echinacea purpurea",
        categoria = "Inmune",
        descripcion = "La equinácea es una planta originaria de Norteamérica, muy valorada por sus propiedades para fortalecer el sistema inmunológico. Sus flores de color rosa o púrpura son fácilmente reconocibles.",
        beneficios = listOf("Fortalece el sistema inmunológico", "Reduce la duración de resfriados", "Propiedades antiinflamatorias naturales"),
        formaDeUso = "Cápsula o té, máximo 2 semanas continuas. Descansar 1 semana antes de retomar.",
        contraindicaciones = "No usar en personas con enfermedades autoinmunes. Consultar médico si se toman inmunosupresores.",
        imagenRes = R.drawable.echinacea
    ),
    Planta(
        id = 4,
        nombreComun = "Jengibre",
        nombreCientifico = "Zingiber officinale",
        categoria = "Antiinflamatorio",
        descripcion = "El jengibre es una raíz originaria del sudeste asiático con miles de años de uso medicinal. Su sabor picante y cálido proviene del gingerol, su principal compuesto activo.",
        beneficios = listOf("Potente antiinflamatorio natural", "Mejora la circulación sanguínea", "Alivia náuseas y mareos"),
        formaDeUso = "Té con 1 rodaja fresca en agua caliente por 5 minutos. También rallado en comidas o en cápsulas.",
        contraindicaciones = "Usar con cautela en personas con gastritis o úlceras. Consultar médico si se toman anticoagulantes.",
        imagenRes = R.drawable.jengibre
    ),
    Planta(
        id = 5,
        nombreComun = "Aloe Vera",
        nombreCientifico = "Aloe barbadensis miller",
        categoria = "Digestivo",
        descripcion = "El aloe vera es una planta suculenta con propiedades medicinales extraordinarias. Su gel transparente interior es rico en vitaminas, minerales y aminoácidos esenciales.",
        beneficios = listOf("Cicatriza y regenera la piel", "Mejora la digestión y el tránsito intestinal", "Propiedades antibacterianas y antifúngicas"),
        formaDeUso = "Aplicar gel directamente sobre la piel. Para uso interno, 2 cucharadas de gel puro en ayunas.",
        contraindicaciones = "No consumir la parte amarilla (látex) ya que es laxante fuerte. Evitar durante el embarazo.",
        imagenRes = R.drawable.aloe_vera
    ),
    Planta(
        id = 6,
        nombreComun = "Valeriana",
        nombreCientifico = "Valeriana officinalis",
        categoria = "Relajante",
        descripcion = "La valeriana es una planta herbácea conocida principalmente por sus propiedades sedantes y ansiolíticas. Sus raíces contienen los principios activos más potentes.",
        beneficios = listOf("Combate el insomnio eficazmente", "Reduce la ansiedad y el nerviosismo", "Relaja los músculos y reduce calambres"),
        formaDeUso = "Infusión de raíz seca 30 minutos antes de dormir. También disponible en cápsulas o extracto.",
        contraindicaciones = "No combinar con alcohol ni medicamentos sedantes. No conducir después de tomarla. Evitar en embarazo.",
        imagenRes = R.drawable.valeriana
    ),
    Planta(
        id = 7,
        nombreComun = "Menta",
        nombreCientifico = "Mentha piperita",
        categoria = "Digestivo",
        descripcion = "La menta es una hierba aromática refrescante con múltiples aplicaciones medicinales. Su principal compuesto activo es el mentol, responsable de su característico efecto frío.",
        beneficios = listOf("Alivia dolores de estómago y espasmos", "Refresca el aliento naturalmente", "Alivia dolores de cabeza por tensión"),
        formaDeUso = "Infusión de hojas frescas o secas. Para dolor de cabeza, aplicar aceite esencial en las sienes.",
        contraindicaciones = "No aplicar aceite esencial puro en bebés ni niños pequeños. Evitar en personas con reflujo severo.",
        imagenRes = R.drawable.menta
    ),
    Planta(
        id = 8,
        nombreComun = "Romero",
        nombreCientifico = "Rosmarinus officinalis",
        categoria = "Antiinflamatorio",
        descripcion = "El romero es un arbusto aromático mediterráneo con propiedades medicinales reconocidas desde la antigüedad. Es rico en antioxidantes y compuestos antiinflamatorios.",
        beneficios = listOf("Mejora la memoria y concentración", "Estimula la circulación sanguínea", "Antioxidante y antiinflamatorio potente"),
        formaDeUso = "Infusión de ramitas frescas. También en aceite para masajes o inhalaciones de vapor.",
        contraindicaciones = "Evitar dosis altas en embarazo. No usar aceite esencial en personas con epilepsia o hipertensión.",
        imagenRes = R.drawable.romero
    ),
    Planta(
        id = 9,
        nombreComun = "Árnica",
        nombreCientifico = "Arnica montana",
        categoria = "Antiinflamatorio",
        descripcion = "El árnica es una planta de montaña muy valorada en medicina natural por sus potentes propiedades antiinflamatorias y analgésicas, especialmente para uso externo.",
        beneficios = listOf("Reduce golpes, moretones e inflamación", "Alivia dolores musculares y articulares", "Acelera la recuperación de lesiones deportivas"),
        formaDeUso = "Aplicar crema o gel de árnica en la zona afectada. En compresas con infusión concentrada.",
        contraindicaciones = "USO EXTERNO SOLAMENTE. No aplicar en heridas abiertas. Puede causar dermatitis en piel sensible.",
        imagenRes = R.drawable.arnica
    ),
    Planta(
        id = 10,
        nombreComun = "Tomillo",
        nombreCientifico = "Thymus vulgaris",
        categoria = "Inmune",
        descripcion = "El tomillo es una hierba aromática con potentes propiedades antisépticas y expectorantes. Rico en timol, un compuesto con demostradas propiedades antimicrobianas.",
        beneficios = listOf("Alivia tos y problemas respiratorios", "Propiedades antibacterianas y antisépticas", "Fortalece el sistema inmunológico"),
        formaDeUso = "Infusión de ramitas frescas con miel para la tos. Gárgaras para infecciones de garganta.",
        contraindicaciones = "Evitar dosis medicinales altas en embarazo. Puede interactuar con anticoagulantes.",
        imagenRes = R.drawable.tomillo
    )
)
