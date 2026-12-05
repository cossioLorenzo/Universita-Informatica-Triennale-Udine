function [] = chebyshev(f,a,b,n)
    % 1. Generazione di n+1 nodi (per un polinomio di grado n)
    i = 0:n;
    
    % Nodi di Chebyshev sull'intervallo [-1, 1] e mappatura su [a, b]
    nodi_cheby_std = cos((2*i + 1) / (2*n + 2) * pi); 
    nodi_cheby = 0.5 * (a + b + (b - a) * nodi_cheby_std);
    
    % Nodi equispaziati (Normali)
    nodi_norm = linspace(a, b, n + 1);
    
    % 2. Calcolo dei coefficienti dei polinomi interpolanti
    coeff_cheby = polyfit(nodi_cheby, f(nodi_cheby), n);
    coeff_norm  = polyfit(nodi_norm, f(nodi_norm), n);
    
    % 3. Griglia fitta per il plot (1000 punti per curve fluide)
    tt = linspace(a, b, 1000);
    
    % 4. Grafico
    figure;
    plot(tt, f(tt), 'k--', 'LineWidth', 1.5); % Funzione originale in nero tratteggiato
    hold on;
    grid on;
    
    plot(tt, polyval(coeff_cheby, tt), 'r-', 'LineWidth', 1.5); % Chebyshev in rosso
    plot(tt, polyval(coeff_norm, tt), 'g-', 'LineWidth', 1.5);  % Equispaziati in verde
    
    % Evidenziamo i nodi usati sul grafico
    plot(nodi_cheby, f(nodi_cheby), 'ro', 'MarkerFaceColor', 'r');
    plot(nodi_norm, f(nodi_norm), 'gx', 'MarkerSize', 8);
    
    legend('Funzione Reale', 'Interpolazione Chebyshev', 'Interpolazione Equispaziata', ...
           'Nodi Chebyshev', 'Nodi Equispaziati', 'Location', 'best');
    title(['Confronto Interpolazione (Grado n = ', num2str(n), ')']);
end