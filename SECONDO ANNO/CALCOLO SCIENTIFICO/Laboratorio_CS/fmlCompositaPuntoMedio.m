%Lorenzo Cossio 172843
function [s,err] = fmlCompositaPuntoMedio(f,a,b,N,valEsatto)
s = zeros(1,length(N));
err = ones(1,length(N));
for j=1:length(N)
    n = N(j);
    h = (b-a)/n;
    s(j) = h * sum(f(linspace(a+h/2, b-h/2, n)));
    err(j) = abs(s(j) - valEsatto);
end
figure;
loglog(N,err);
xlabel('Numero di intervalli (N)');
ylabel('Errore Assoluto');
title('Analisi di Convergenza - Formula del Punto Medio Composita');
grid on;
hold on;
end
% x_mid = (a+h/2:h:b-h/2)
% y = f(x)

