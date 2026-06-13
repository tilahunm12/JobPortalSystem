# Setup script for Job Portal System directory structure
$baseDir = "c:\wamp64\www\JOB_PORTAL_SYSTEM"

$directories = @(
    "src\main\java\com\jobportal\model",
    "src\main\java\com\jobportal\view",
    "src\main\java\com\jobportal\controller",
    "src\main\java\com\jobportal\dao",
    "src\main\java\com\jobportal\util",
    "src\main\resources\fxml",
    "src\main\resources\css",
    "src\main\resources\images"
)

foreach ($dir in $directories) {
    $fullPath = Join-Path -Path $baseDir -ChildPath $dir
    if (!(Test-Path -Path $fullPath)) {
        New-Item -ItemType Directory -Force -Path $fullPath | Out-Null
        Write-Host "Created directory: $fullPath"
    } else {
        Write-Host "Directory already exists: $fullPath"
    }
}

Write-Host "Project directory structure created successfully!"
