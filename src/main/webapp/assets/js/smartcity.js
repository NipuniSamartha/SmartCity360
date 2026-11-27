/**
 * SmartCity360 - Interactive Client Scripts
 * JIAT Object Oriented Design Patterns II Final Assessment
 */

document.addEventListener('DOMContentLoaded', function () {
    // Enable Bootstrap tooltips if bootstrap is loaded
    if (typeof bootstrap !== 'undefined' && bootstrap.Tooltip) {
        var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
        tooltipTriggerList.map(function (tooltipTriggerEl) {
            return new bootstrap.Tooltip(tooltipTriggerEl);
        });
    }

    // Auto-dismiss alert boxes after 6 seconds
    setTimeout(function () {
        var alerts = document.querySelectorAll('.alert-dismissible');
        alerts.forEach(function (alert) {
            if (typeof bootstrap !== 'undefined' && bootstrap.Alert) {
                var bsAlert = new bootstrap.Alert(alert);
                bsAlert.close();
            }
        });
    }, 6000);

    // Live slider value displays
    setupRangeDisplay('hourRange', 'hourDisplay', 'h');
    setupRangeDisplay('noiseRange', 'noiseDisplay', ' dB');
    setupRangeDisplay('brightnessRange', 'brightnessDisplay', '%');
    setupRangeDisplay('speedRange', 'speedDisplay', ' km/h');
    setupRangeDisplay('aqiRange', 'aqiDisplay', ' AQI');
});

function setupRangeDisplay(sliderId, displayId, suffix) {
    var slider = document.getElementById(sliderId);
    var display = document.getElementById(displayId);
    if (slider && display) {
        slider.addEventListener('input', function () {
            display.textContent = this.value + (suffix || '');
        });
    }
}

/**
 * Copies text from an element to clipboard
 */
function copyToClipboard(elementId, btnElement) {
    var elem = document.getElementById(elementId);
    if (!elem) return;
    var text = elem.innerText || elem.value;
    navigator.clipboard.writeText(text).then(function () {
        var originalHtml = btnElement.innerHTML;
        btnElement.innerHTML = '<i class="fas fa-check text-success"></i> Copied!';
        setTimeout(function () {
            btnElement.innerHTML = originalHtml;
        }, 2000);
    });
}

/**
 * Loads sample energy meter payload into the Decorator workbench textarea
 */
function loadSamplePayload(meterId, kw, v, a, freq, kwh) {
    var textarea = document.getElementById('rawPayloadInput');
    var meterSelect = document.getElementById('meterIdSelect');
    if (meterSelect) {
        meterSelect.value = meterId;
    }
    if (textarea) {
        var json = JSON.stringify({
            meterId: meterId,
            substationId: "SUB-" + meterId.replace("MTR-", ""),
            timestamp: new Date().toISOString(),
            activePowerKw: parseFloat(kw),
            voltageV: parseFloat(v),
            currentA: parseFloat(a),
            gridFrequencyHz: parseFloat(freq),
            totalKWh: parseFloat(kwh)
        }, null, 2);
        textarea.value = json;
    }
}

/**
 * Populates sample complaint form presets
 */
function loadComplaintPreset(severity, category, desc, address, district) {
    var sevInput = document.getElementById('complaintSeverity');
    var catInput = document.getElementById('complaintCategory');
    var descInput = document.getElementById('complaintDesc');
    var addrInput = document.getElementById('complaintAddress');
    var distInput = document.getElementById('complaintDistrict');

    if (sevInput) sevInput.value = severity;
    if (catInput) catInput.value = category;
    if (descInput) descInput.value = desc;
    if (addrInput) addrInput.value = address;
    if (distInput) distInput.value = district;
}
