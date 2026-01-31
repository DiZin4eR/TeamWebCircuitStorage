-- Student 1
INSERT INTO student (
    created_at,
    email,
    index_number,
    name,
    password,
    role,
    surname
)
SELECT
    '2026-01-15 09:34:55',
    'dizin4er@gmail.com',
    1,
    'Dmytro',
    '$2a$10$fnITgERlhmnzOBucsjv9i.XpoxFPyiurza7RQ73In4nQevOWxNJQK',
    'ADMIN',
    'Zinchuk'
WHERE NOT EXISTS (
    SELECT 1 FROM student WHERE email = 'dizin4er@gmail.com'
);

-- Student 2
INSERT INTO student (
    created_at,
    email,
    index_number,
    name,
    password,
    role,
    surname
)
SELECT
    '2026-01-11 15:05:06.058112',
    's100939@pollub.edu.pl',
    100939,
    'Dmytro',
    '$2a$10$S/9ATVrYW8k/e1wleVAlOeAs4A.W9E4KllnzTHdGIAGcG7q31YV66',
    'STUDENT',
    'Zinchuk'
WHERE NOT EXISTS (
    SELECT 1 FROM student WHERE email = 's100939@pollub.edu.pl'
);

-- Student 3
INSERT INTO student (
    created_at,
    email,
    index_number,
    name,
    password,
    role,
    surname
)
SELECT
    '2026-01-14 09:57:27.456320',
    's100999@pollub.edu.pl',
    100999,
    'Julita',
    '$2a$10$/9pfGScwdIw2lGQBphNdju22PFfOIcWugja5cShswz4pXYeKQPs',
    'STUDENT',
    'Baranowska'
WHERE NOT EXISTS (
    SELECT 1 FROM student WHERE email = 's100999@pollub.edu.pl'
);

-- Arduino Nano
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'ARDUINO',
    '2026-01-15 18:32:13.430770',
    'https://docs.arduino.cc/resources/datasheets/A000005-datasheet.pdf',
    'ARDUINO NANO',
    'Arduino Nano',
    'https://cdn.shopify.com/s/files/1/0438/4735/2471/files/A000005_03.front_1200x900.jpg?v=1753434497',
    0, 8, 8
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'ARDUINO NANO'
);

-- Arduino Uno
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'ARDUINO',
    '2026-01-15 20:09:19.315575',
    'https://docs.arduino.cc/resources/datasheets/A000066-datasheet.pdf',
    'ARDUINO UNO',
    'Arduino Uno',
    'https://cdn11.bigcommerce.com/s-2fbyfnm8ev/images/stencil/1280x1280/products/2316/8319/A000066_03.front_970c6014-61ab-4226-a20f-14cc6d8d682c_1000x750__63489.1756535186.jpg?c=2',
    21, 3, 24
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'ARDUINO UNO'
);

-- Arduino Mega
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'ARDUINO',
    '2026-01-18 01:24:32.557308',
    'https://docs.arduino.cc/resources/datasheets/A000067-datasheet.pdf',
    'ARDUINO MEGA',
    'Arduino Mega',
    'https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhzkG2go0OF0mPCDZjWWiuh4RVmoICFyHwLLvzBlONfnc5ODS7JD3JyCo9hPwXBa_NGvcXWuJj3Tf7PaDTHDhVbDY2k0-MnLwlZMD-G_ry-FW4wV3WCNTwwMKskjeF4EuodiTgzMzHThPaH/s1600/ArduinoMega2560_R3_Front_450px.jpg',
    18, 6, 24
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'ARDUINO MEGA'
);

-- Czujnik odległości
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'SENSOR',
    '2026-01-18 11:13:45.299209',
    'https://elektroweb.pl/pl/czujniki-odleglosci/24-ultradzwiekowy-czujnik-odleglosci-hc-sr04-arduino-rpi.html',
    'HC-SR04',
    'Czujnik odległości',
    'https://cdn2.botland.com.pl/119036-large_default/ultradzwiekowy-czujnik-odleglosci-hc-sr04-2-200cm-justpi.jpg',
    8, 2, 10
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'HC-SR04'
);

-- Czujnik wilgotności
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'SENSOR',
    '2026-01-18 11:17:46.990360',
    'https://botland.com.pl/czujniki-wilgotnosci/1588-czujnik-wilgotnosci-gleby-5904422368289.html',
    'MOD-01588',
    'Czujnik wilgotności',
    'https://cdn2.botland.com.pl/110863-pdt_540/czujnik-sonda-do-pomiaru-wilgotnosci-gleby-analogowy-waveshare-9527.jpg',
    12, 0, 12
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'MOD-01588'
);

-- Servo mechanizm
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'MOTOR',
    '2026-01-18 11:18:53.441623',
    'https://botland.com.pl/serwa-typu-micro/9159-serwo-feetech-fs90-micro-5904422305871.html',
    'FS90',
    'Servo mechanizm',
    'https://cdn1.botland.com.pl/45918-pdt_540/serwo-feetech-fs90-micro.jpg',
    14, 0, 14
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'FS90'
);

-- Hobby Motor
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'MOTOR',
    '2026-01-18 11:19:55.851382',
    'https://botland.com.pl/silniki-dc-bez-przekladni/20804-hobby-motor-mini-silnik-m260-1-3v-sparkfun-rob-11696-5904422379063.html',
    'M260',
    'Hobby Motor',
    'https://cdn3.botland.com.pl/105902-pdt_540/hobby-motor-mini-silnik-m260-1-3v-sparkfun-rob-11696.jpg',
    5, 0, 5
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'M260'
);

-- Breadboard płytka stykowa
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'BREADBOARD',
    '2026-01-18 11:20:43.552271',
    'https://botland.com.pl/plytki-stykowe/19943-plytka-stykowa-justpi-830-otworow-5904422328610.html',
    '830',
    'Breadboard płytka stykowa',
    'https://cdn1.botland.com.pl/104368-pdt_540/plytka-stykowa-justpi-830-otworow.jpg',
    12, 4, 16
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = '830'
);

-- Czujnik temperatury i wilgotności
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'SENSOR',
    '2026-01-18 11:21:46.259407',
    'https://botland.com.pl/czujniki-multifunkcyjne/1886-czujnik-temperatury-i-wilgotnosci-dht11-modul-przewody-5903351242448.html',
    'DHT11',
    'Czujnik temperatury i wilgotności',
    'https://cdn3.botland.com.pl/81559-pdt_540/czujnik-temperatury-i-wilgotnosci-dht11-modul-przewody.jpg',
    2, 4, 6
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'DHT11'
);

-- Arduino Mega Rev3
INSERT INTO element_model (
    category,
    created_at,
    datasheet_url,
    model,
    name,
    image_url,
    available,
    loaned,
    total_amount
)
SELECT
    'ARDUINO',
    '2026-01-21 09:05:52.438904',
    'https://docs.arduino.cc/resources/datasheets/A000067-datasheet.pdf',
    'MEGA REV3',
    'Arduino Mega Rev3',
    'https://blogger.googleusercontent.com/img/b/R29vZ2xl/AVvXsEhzkG2go0OF0mPCDZjWWiuh4RVmoICFyHwLLvzBlONfnc5ODS7JD3JyCo9hPwXBa_NGvcXWuJj3Tf7PaDTHDhVbDY2k0-MnLwlZMD-G_ry-FW4wV3WCNTwwMKskjeF4EuodiTgzMzHThPaH/s1600/ArduinoMega2560_R3_Front_450px.jpg',
    100, 0, 100
WHERE NOT EXISTS (
    SELECT 1 FROM element_model WHERE model = 'MEGA REV3'
);

INSERT INTO loan (
    amount,
    created_at,
    status,
    element_model_id,
    student_id
)
SELECT 4, '2026-01-15 20:09:40.893533', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-15 20:09:40.893533'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO UNO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 6, '2026-01-15 20:09:55.986435', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-15 20:09:55.986435'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO UNO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 2, '2026-01-15 20:09:57.936843', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-15 20:09:57.936843'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-15 20:31:19.625941', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-15 20:31:19.625941'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 12, '2026-01-15 21:50:00.460778', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-15 21:50:00.460778'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO UNO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-17 17:38:23.694298', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-17 17:38:23.694298'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 2, '2026-01-17 22:10:53.278991', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-17 22:10:53.278991'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 2, '2026-01-17 22:11:00.803100', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-17 22:11:00.803100'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-17 22:11:59.242248', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-17 22:11:59.242248'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 3, '2026-01-17 22:12:01.264658', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO UNO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-17 22:12:01.264658'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO UNO')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-18 11:32:55.332900', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'BREADBOARD'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'BREADBOARD') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-18 11:32:55.332900'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'BREADBOARD')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 3, '2026-01-21 09:00:46.490185', 'RETURNED',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-21 09:00:46.490185'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-23 13:09:34.017425', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'MEGA REV3'),
    (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
WHERE
    (SELECT id FROM element_model WHERE model = 'MEGA REV3') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 'dizin4er@gmail.com') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-23 13:09:34.017425'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'MEGA REV3')
          AND student_id = (SELECT id FROM student WHERE email = 'dizin4er@gmail.com')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-23 13:16:14.201692', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'BREADBOARD'),
    (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
WHERE
    (SELECT id FROM element_model WHERE model = 'BREADBOARD') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-23 13:16:14.201692'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'BREADBOARD')
          AND student_id = (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 6, '2026-01-23 13:16:16.621958', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'FS90'),
    (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
WHERE
    (SELECT id FROM element_model WHERE model = 'FS90') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-23 13:16:16.621958'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'FS90')
          AND student_id = (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 2, '2026-01-23 13:16:18.803431', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'MOD-01588'),
    (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
WHERE
    (SELECT id FROM element_model WHERE model = 'MOD-01588') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-23 13:16:18.803431'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'MOD-01588')
          AND student_id = (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
    );

INSERT INTO loan (amount, created_at, status, element_model_id, student_id)
SELECT 4, '2026-01-23 13:53:41.794974', 'ACTIVE',
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO'),
    (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
WHERE
    (SELECT id FROM element_model WHERE model = 'ARDUINO NANO') IS NOT NULL
    AND (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl') IS NOT NULL
    AND NOT EXISTS (
        SELECT 1 FROM loan
        WHERE created_at = '2026-01-23 13:53:41.794974'
          AND element_model_id = (SELECT id FROM element_model WHERE model = 'ARDUINO NANO')
          AND student_id = (SELECT id FROM student WHERE email = 's100999@pollub.edu.pl')
    );

