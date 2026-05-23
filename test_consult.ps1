try {
    $body = @{
        rucComprobante = "20123456789"
        tipoComprobante = "20"
        serieComprobante = "R001"
        numeroComprobante = "123"
        username = "20123456789MODDATOS"
        password = "MODDATOS"
    } | ConvertTo-Json

    $res = Invoke-WebRequest -Uri 'http://localhost:8091/api/sunat/get-status-cdr' `
        -Method Post `
        -ContentType 'application/json' `
        -Body $body `
        -ErrorAction Stop

    Write-Output "STATUS: $($res.StatusCode)"
    Write-Output "RESPONSE:"
    Write-Output $res.Content
} catch {
    Write-Output "ERROR STATUS: $($_.Exception.Response.StatusCode)"
    $stream = $_.Exception.Response.GetResponseStream()
    $reader = New-Object System.IO.StreamReader($stream)
    Write-Output "ERROR RESPONSE:"
    Write-Output $reader.ReadToEnd()
}
