Software Quality Evaluation Tool (ISO/IEC 25010)
This is a Java-based measurement tool I developed to evaluate the quality of software systems according to the ISO/IEC 25010 and ISO/IEC 25023 standards. 
The project focuses on using Object-Oriented Programming (OOP) principles and the Java Collections Framework to manage and report software quality metrics.

What it does?
The program allows for the evaluation of various software types (such as Web, Mobile, or Enterprise) by processing specific quality metrics. 
It converts raw measurement data into a normalized 1-5 score, calculates weighted averages for different quality dimensions, and generates a structured report.
A key feature of the tool is the Gap Analysis, which identifies the weakest area of the software to highlight where improvements are most needed.

Key Features:
Standardized Scoring: Automatically normalizes raw values into a 1-5 scale based on ISO formulas, handling both "higher is better" and "lower is better" scenarios .

Weighted Evaluation: Calculates dimension and overall system scores by considering the relative importance (weight) of each metric and characteristic.
+1

Data Management: Uses HashMap for fast category-based access and ArrayList for managing dynamic lists of criteria.

Comprehensive Reporting: Provides a detailed console output including metric scores, quality labels (Excellent, Good, etc.), and the calculated quality gap
