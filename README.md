# Создаем файл с описанием проекта
echo # Телефонный справочник > README.md
echo. >> README.md
echo Java-приложение телефонного справочника с графическим интерфейсом >> README.md
echo. >> README.md
echo ## Как запустить >> README.md
echo \`\`\`bash >> README.md
echo mvn clean package >> README.md
echo java -jar target/PhoneBook-1.0.0.jar >> README.md
echo \`\`\` >> README.md
