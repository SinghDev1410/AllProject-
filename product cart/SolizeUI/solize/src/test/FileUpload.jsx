import React, { useState } from 'react';
import axios from 'axios';
import * as XLSX from 'xlsx';
import mammoth from 'mammoth';
import pptxgen from 'pptxgenjs';
import './FileUpload.css';

const FileUpload = () => {
  const [file, setFile] = useState(null);
  const [fileContent, setFileContent] = useState('');
  const [message, setMessage] = useState('');

  // Handle file change
  const handleFileChange = (event) => {
    const selectedFile = event.target.files[0];
    if (selectedFile) {
      setFile(selectedFile);
      readFileContent(selectedFile);
    }
  };

  // Read content from the uploaded file
  const readFileContent = (file) => {
    const fileType = file.name.split('.').pop().toLowerCase();

    switch (fileType) {
      case 'docx':
        readDocx(file);
        break;
      case 'xls':
      case 'xlsx':
        readExcel(file);
        break;
      case 'pptx':
        readPptx(file);
        break;
      default:
        setMessage('Unsupported file type');
    }
  };

  // Read Word file (.docx)
  const readDocx = (file) => {
    const reader = new FileReader();
    reader.onload = (event) => {
      const arrayBuffer = event.target.result;
      mammoth.extractRawText({ arrayBuffer })
        .then((result) => {
          setFileContent(result.value); // Set the file content to state
        })
        .catch((err) => {
          setMessage('Error reading DOCX file');
          console.error(err);
        });
    };
    reader.readAsArrayBuffer(file);
  };

  // Read Excel file (.xls or .xlsx)
  const readExcel = (file) => {
    const reader = new FileReader();
    reader.onload = (event) => {
      const binaryStr = event.target.result;
      const workbook = XLSX.read(binaryStr, { type: 'binary' });

      // Let's assume the first sheet contains the data
      const sheet = workbook.Sheets[workbook.SheetNames[0]];
      const sheetData = XLSX.utils.sheet_to_html(sheet); // Convert sheet to HTML table

      setFileContent(sheetData); // Set the sheet data to state
    };
    reader.readAsBinaryString(file);
  };

  // Read PowerPoint file (.pptx)
  const readPptx = (file) => {
    const reader = new FileReader();
    reader.onload = (event) => {
      const arrayBuffer = event.target.result;
      const zip = new JSZip();
      zip.loadAsync(arrayBuffer)
        .then((zipFile) => {
          const pptx = new pptxgen();
          pptx.load(zipFile);
          let slideText = '';
          pptx.slides.forEach((slide, index) => {
            slideText += `<h3>Slide ${index + 1}</h3><p>${slide.text}</p>`;
          });
          setFileContent(slideText); // Set slide content to state
        })
        .catch((err) => {
          setMessage('Error reading PPTX file');
          console.error(err);
        });
    };
    reader.readAsArrayBuffer(file);
  };

  return (
    <div className="file-upload-container">
      <h2>Upload a File</h2>

      {/* File Upload Input */}
      <input 
        type="file" 
        accept=".docx,.xls,.xlsx,.pptx" 
        onChange={handleFileChange} 
      />
      
      {/* File Content */}
      {fileContent && (
        <div className="file-content">
          <h3>File Content</h3>
          <div dangerouslySetInnerHTML={{ __html: fileContent }} />
        </div>
      )}

      {/* Message */}
      {message && <p className="message">{message}</p>}
    </div>
  );
};

export default FileUpload;
