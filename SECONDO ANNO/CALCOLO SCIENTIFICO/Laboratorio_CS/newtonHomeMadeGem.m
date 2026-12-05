%metodo di newton artigianale
function [x, x_hist, err, h_err, p] = newtonHomeMadeGem(f, df, x0, tol, k_max)

if f(x0) == 0 
    x = x0;
    x_hist = x0;
    err = 0;
    h_err = 0;
    p = NaN;
    return
end

% Preallocazione dei vettori
x_hist = NaN(1, k_max+1);
h_err = NaN(1, k_max); % L'errore stimato ha al massimo k_max elementi

x = x0;
x_hist(1) = x0;
err = tol + 1;
k = 1;

while k <= k_max && err >= tol
    x_old = x;
    x = x_old - f(x_old)/df(x_old);
    
    err = abs(x - x_old);
    h_err(k) = err; % Salva l'errore corrente
    
    k = k + 1;
    x_hist(k) = x;
end

x_hist = x_hist(1:k);
h_err = h_err(1:k-1);

% Prendiamo solo le iterazioni stabili prima del crollo a zero.
% Escludiamo le ultime due iterate dove subentra il rumore numerico.
if length(h_err) > 3
    er_x = h_err(1:end-2);
    er_y = h_err(2:end-1);
    
    X = log(er_x);
    Y = log(er_y);
    
    % Questo restituisce un vettore di DUE elementi: [p, ln(L)]
    para = polyfit(X, Y, 1); 
    p = para(1); % Prende SOLO il coefficiente angolare (un numero singolo!)
else
    p = NaN;
    X = []; Y = [];
    disp('Troppe poche iterazioni per calcolare l''ordine p.');
end

% --- GRAFICO LOGLOG ---
figure;
if ~isempty(X)
    % Grafichiamo i punti
    loglog(er_x, er_y, 'ro', 'MarkerFaceColor', 'r', 'MarkerSize', 8);
    hold on;
    % Grafichiamo la retta del fit
    loglog(er_x, exp(polyval(para, X)), 'b-', 'LineWidth', 2);
    title(['Ordine di convergenza p stimato: ', num2str(p)]);
else
    loglog(h_err(1:end-1), h_err(2:end), '-o');
    title('Iterazioni insufficienti per il fit');
end
grid on;
xlabel('Errore al passo k (e_k)');
ylabel('Errore al passo k+1 (e_{k+1})'); 

end