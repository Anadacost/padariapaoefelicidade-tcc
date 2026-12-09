
document.addEventListener("DOMContentLoaded", function () {

    // =====================================
    // CPF - MÁXIMO DE 11 NÚMEROS
    // Formato: 000.000.000-00
    // =====================================

    const campoCPF = document.getElementById("cpf");

    if (campoCPF) {

        campoCPF.setAttribute("maxlength", "14");
        campoCPF.setAttribute("inputmode", "numeric");

        campoCPF.addEventListener("input", function () {

            let numeros = this.value.replace(/\D/g, "");

            // Nunca permite mais de 11 números
            numeros = numeros.substring(0, 11);

            if (numeros.length > 9) {
                numeros = numeros.replace(
                    /^(\d{3})(\d{3})(\d{3})(\d{1,2})$/,
                    "$1.$2.$3-$4"
                );
            } else if (numeros.length > 6) {
                numeros = numeros.replace(
                    /^(\d{3})(\d{3})(\d{1,3})$/,
                    "$1.$2.$3"
                );
            } else if (numeros.length > 3) {
                numeros = numeros.replace(
                    /^(\d{3})(\d{1,3})$/,
                    "$1.$2"
                );
            }

            this.value = numeros;
        });
    }


    // =====================================
    // TELEFONE - MÁXIMO DE 11 NÚMEROS
    // Formato: (00) 00000-0000
    // =====================================

    const campoTelefone = document.getElementById("telefone");

    if (campoTelefone) {

        campoTelefone.setAttribute("maxlength", "15");
        campoTelefone.setAttribute("inputmode", "numeric");

        campoTelefone.addEventListener("input", function () {

            let numeros = this.value.replace(/\D/g, "");

            // Nunca permite mais de 11 números
            numeros = numeros.substring(0, 11);

            let formatado = "";

            if (numeros.length > 0) {
                formatado = "(" + numeros.substring(0, 2);
            }

            if (numeros.length >= 3) {
                formatado += ") ";

                if (numeros.length <= 10) {
                    formatado += numeros.substring(2, 6);

                    if (numeros.length > 6) {
                        formatado += "-" + numeros.substring(6, 10);
                    }

                } else {
                    formatado += numeros.substring(2, 7);

                    if (numeros.length > 7) {
                        formatado += "-" + numeros.substring(7, 11);
                    }
                }
            }

            this.value = formatado;
        });
    }

});
