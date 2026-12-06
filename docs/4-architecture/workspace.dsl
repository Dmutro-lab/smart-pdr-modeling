workspace "Smart PDR" "Interactive platform for learning Ukrainian traffic rules and preparing for the theoretical driving exam." {

    model {
        student = person "Учень" "Вивчає правила дорожнього руху та проходить тестування."
        admin = person "Адміністратор" "Керує навчальними матеріалами, питаннями та тестами."

        smartPDR = softwareSystem "Smart PDR" "Платформа для навчання ПДР та підготовки до теоретичного іспиту." {
            webApp = container "Web App" "Інтерфейс для вивчення правил, проходження тестів та перегляду прогресу." "HTML, CSS, JavaScript" "Browser"
            api = container "API" "Обробляє запити, реалізує бізнес-правила, перевіряє відповіді та розраховує результати тестів." "Python"
            database = container "Database" "Зберігає користувачів, навчальні матеріали, питання, відповіді та результати тестування." "SQLite" "Database"
        }

        questionSource = softwareSystem "Ресурс тестових питань ГСЦ МВС" "Зовнішнє джерело офіційних тестових питань." "External"

        student -> webApp "Вивчає правила та проходить тестування"
        admin -> webApp "Керує навчальними матеріалами та тестами"
        webApp -> api "Надсилає запити" "JSON/HTTP"
        api -> database "Читає та зберігає дані" "SQL"
        admin -> questionSource "Використовує як джерело тестових питань"
    }

    views {
        systemContext smartPDR "context" {
            include *
            autolayout tb
        }
        container smartPDR "containers" {
            include *
            autolayout tb
        }
        styles {
            element "Person" {
                shape Person
                background #08427b
                color #ffffff
            }
            element "Software System" {
                background #1168bd
                color #ffffff
            }
            element "External" {
                background #8a8a8a
                color #ffffff
            }
            element "Container" {
                background #438dd5
                color #ffffff
            }
            element "Database" {
                shape Cylinder
            }
            element "Browser" {
                shape WebBrowser
            }
        }
    }
}