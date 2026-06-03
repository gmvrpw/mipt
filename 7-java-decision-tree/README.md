# Java Decision Tree

*Семестр 7 в ВШПИ МФТИ — государственный экзамен по специальности.*

Реализация классификационного решающего дерева с нуля на Java.

В качестве демонстрации обучаем дерево на датасете Titanic и сравниваем
два критерия разбиения — Gini и Entropy.

## Структура

Gradle multi-module (`settings.gradle.kts` → `app`, `ml`):

- `ml` — библиотека: `DecisionTree` с настраиваемой `DecisionTreeConfig`
  (`maxDepth`, `maxLeafNodes`, `minSamplesToSplit`, `minSamplesToLeaf`,
  `nJobs`), интерфейсы датасетов (`ClassificationDataset`, `Distribution`,
  `Splitted`) и критерии разбиения (`GiniCriterion`, `EntropyCriterion`).
  Перебор фич при поиске лучшего сплита распараллелен через
  `ExecutorService`.
- `app` — точка входа: качает CSV Titanic с GitHub, препроцессит, делит
  на train/test и обучает дерево обоими критериями, печатает метрики
  (время обучения, число листьев, train/test accuracy).
- `buildSrc` — конвенции Gradle (`buildlogic.java-application-conventions`,
  `buildlogic.java-library-conventions`).

## Стек

- Java + Gradle
- `org.apache.commons:commons-text`
- `com.opencsv:opencsv`

## Запуск

```shell
./gradlew :app:run
```

Пример вывода:

```
Total samples: ...
Features: [Pclass, Sex, Age, SibSp, Parch, Fare, Embarked]
=== Training with Gini criterion ===
Training time: ... ms
Train accuracy: 0.xxxx
Test accuracy: 0.xxxx

=== Training with Entropy criterion ===
...
```
